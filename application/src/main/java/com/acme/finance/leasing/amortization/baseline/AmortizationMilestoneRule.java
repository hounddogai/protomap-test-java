package com.acme.finance.leasing.amortization.baseline;

import java.util.List;

/** A rule a amortization milestone must pass. Check returns its problems, or none. */
public interface AmortizationMilestoneRule {
    List<String> check(AmortizationMilestone item);
}
