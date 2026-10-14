package com.acme.finance.leasing.renewal.tier;

import java.util.List;

/** A rule a renewal cycle must pass. Check returns its problems, or none. */
public interface RenewalCycleRule {
    List<String> check(RenewalCycle item);
}
