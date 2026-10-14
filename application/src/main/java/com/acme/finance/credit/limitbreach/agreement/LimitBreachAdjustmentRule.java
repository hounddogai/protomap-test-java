package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;

/** A rule a limit breach adjustment must pass. Check returns its problems, or none. */
public interface LimitBreachAdjustmentRule {
    List<String> check(LimitBreachAdjustment item);
}
