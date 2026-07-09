package re.edu.identityservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class MockProductController {

    @GetMapping
    public String getProducts() {
        return "Truy cập thành công vào Product Service (Mock) thông qua API Gateway!";
    }
}