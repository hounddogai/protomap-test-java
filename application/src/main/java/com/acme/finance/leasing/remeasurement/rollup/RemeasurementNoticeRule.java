package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;

/** A rule a remeasurement notice must pass. Check returns its problems, or none. */
public interface RemeasurementNoticeRule {
    List<String> check(RemeasurementNotice item);
}
