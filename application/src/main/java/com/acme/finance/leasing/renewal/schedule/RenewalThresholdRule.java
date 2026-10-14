package com.acme.finance.leasing.renewal.schedule;

import java.util.List;

/** A rule a renewal threshold must pass. Check returns its problems, or none. */
public interface RenewalThresholdRule {
    List<String> check(RenewalThreshold item);
}
