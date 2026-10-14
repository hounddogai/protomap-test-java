package com.acme.finance.leasing.amortization.policy;

import java.util.List;

/** A rule a primary amortization cycle must pass. Check returns its problems, or none. */
public interface PrimaryAmortizationCycleRule {
    List<String> check(PrimaryAmortizationCycle item);
}
