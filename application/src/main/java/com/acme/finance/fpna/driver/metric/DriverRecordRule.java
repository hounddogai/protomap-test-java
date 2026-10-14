package com.acme.finance.fpna.driver.metric;

import java.util.List;

/** A rule a driver record must pass. Check returns its problems, or none. */
public interface DriverRecordRule {
    List<String> check(DriverRecord item);
}
