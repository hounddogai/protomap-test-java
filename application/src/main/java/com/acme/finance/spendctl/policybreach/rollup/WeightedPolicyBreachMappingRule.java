package com.acme.finance.spendctl.policybreach.rollup;

import java.util.List;

/** A rule a weighted policy breach mapping must pass. Check returns its problems, or none. */
public interface WeightedPolicyBreachMappingRule {
    List<String> check(WeightedPolicyBreachMapping item);
}
