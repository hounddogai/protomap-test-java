package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.List;

/** A rule a batched limit breach adjustment must pass. Check returns its problems, or none. */
public interface BatchedLimitBreachAdjustmentRule {
    List<String> check(BatchedLimitBreachAdjustment item);
}
