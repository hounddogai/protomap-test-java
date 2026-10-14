package com.acme.finance.fpna.driver.milestone;

import java.util.List;

/** A rule a driver allocation must pass. Check returns its problems, or none. */
public interface DriverAllocationRule {
    List<String> check(DriverAllocation item);
}
