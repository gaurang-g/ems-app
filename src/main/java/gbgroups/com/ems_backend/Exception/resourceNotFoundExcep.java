package gbgroups.com.ems_backend.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class resourceNotFoundExcep extends RuntimeException
{
    public resourceNotFoundExcep(String message)
    {
        super(message);
    }
}
