package com.acme.finance.spendctl.policybreach.forecast;

import java.util.List;

/** A rule a capped policy breach adjustment must pass. Check returns its problems, or none. */
public interface CappedPolicyBreachAdjustmentRule {
    List<String> check(CappedPolicyBreachAdjustment item);
}
