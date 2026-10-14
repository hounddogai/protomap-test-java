package com.acme.finance.spendctl.policybreach.assignment;

import java.util.List;

/** A rule a weighted policy breach summary must pass. Check returns its problems, or none. */
public interface WeightedPolicyBreachSummaryRule {
    List<String> check(WeightedPolicyBreachSummary item);
}
