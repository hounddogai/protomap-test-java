package com.acme.finance.leasing.amortization.amortizationcycle;

import java.util.List;

/** A rule a default amortization cycle must pass. Check returns its problems, or none. */
public interface DefaultAmortizationCycleRule {
    List<String> check(DefaultAmortizationCycle item);
}
