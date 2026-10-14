package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;

/** A rule a policy breach adjustment must pass. Check returns its problems, or none. */
public interface PolicyBreachAdjustmentRule {
    List<String> check(PolicyBreachAdjustment item);
}
