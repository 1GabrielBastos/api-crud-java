package br.com.crudsimples.crudsimples.Services;
import br.com.crudsimples.crudsimples.DTOs.UserRequest;
import br.com.crudsimples.crudsimples.DTOs.UserResponse;
import br.com.crudsimples.crudsimples.Repository.UserRepository;
import br.com.crudsimples.crudsimples.entities.User;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserResponse create(UserRequest dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());

        User saved = userRepository.save(user);

        return new UserResponse(saved.getId(), saved.getName(), saved.getPhone(), saved.getEmail());
    }

    // Listar todos
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponse(user.getId(), user.getName(), user.getPhone(), user.getEmail()))
                .collect(Collectors.toList());
    }


    public UserResponse findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        return new UserResponse(user.getId(), user.getName(), user.getPhone(), user.getEmail());
    }

    public UserResponse findByName(String name){
        User user = userRepository.findByName(name)
                .orElseThrow(()-> new RuntimeException("Usuario nao encontrado!"));
        return new UserResponse(user.getId(), user.getName(), user.getPhone(), user.getEmail());
    }


    public UserResponse update(Long id, UserRequest dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        user.setName(dto.getName());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());

        User updated = userRepository.save(user);

        return new UserResponse(updated.getId(), updated.getName(), updated.getPhone(), updated.getEmail());
    }


    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Usuário não encontrado");
        }
        userRepository.deleteById(id);
    }
}


