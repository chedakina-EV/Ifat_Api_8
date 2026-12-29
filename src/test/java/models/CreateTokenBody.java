package models;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class CreateTokenBody {
    private String username;
    private String password;

    public CreateTokenBody(String username, String password) {
        this.username = username;
        this.password = password;
    }
}


