package com.acme.finance.fpna.driver.milestone;

import java.util.List;

/** A rule a global driver record must pass. Check returns its problems, or none. */
public interface GlobalDriverRecordRule {
    List<String> check(GlobalDriverRecord item);
}
