package com.acme.finance.spendctl.receipt.plan;

import java.util.List;

/** A rule a seasonal receipt plan must pass. Check returns its problems, or none. */
public interface SeasonalReceiptPlanRule {
    List<String> check(SeasonalReceiptPlan item);
}
