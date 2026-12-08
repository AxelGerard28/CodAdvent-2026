package workshop;

import java.time.Clock;
import java.time.LocalDateTime;

public class UTCTimer implements Timer{

    @Override
    public LocalDateTime now(){
        return LocalDateTime.now(Clock.systemUTC());
    }
}
