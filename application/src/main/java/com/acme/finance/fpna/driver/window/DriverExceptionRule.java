package com.acme.finance.fpna.driver.window;

import java.util.List;

/** A rule a driver exception must pass. Check returns its problems, or none. */
public interface DriverExceptionRule {
    List<String> check(DriverException item);
}
