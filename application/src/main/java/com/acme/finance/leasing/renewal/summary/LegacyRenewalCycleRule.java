package com.acme.finance.leasing.renewal.summary;

import java.util.List;

/** A rule a legacy renewal cycle must pass. Check returns its problems, or none. */
public interface LegacyRenewalCycleRule {
    List<String> check(LegacyRenewalCycle item);
}
