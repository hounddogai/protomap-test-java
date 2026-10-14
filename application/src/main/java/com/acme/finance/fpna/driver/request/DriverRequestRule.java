package com.acme.finance.fpna.driver.request;

import java.util.List;

/** A rule a driver request must pass. Check returns its problems, or none. */
public interface DriverRequestRule {
    List<String> check(DriverRequest item);
}
