package com.acme.finance.leasing.remeasurement.rule;

import java.util.List;

/** A rule a remeasurement digest must pass. Check returns its problems, or none. */
public interface RemeasurementDigestRule {
    List<String> check(RemeasurementDigest item);
}
