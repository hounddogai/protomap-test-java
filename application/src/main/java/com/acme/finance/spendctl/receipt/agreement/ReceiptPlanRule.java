package com.acme.finance.spendctl.receipt.agreement;

import java.util.List;

/** A rule a receipt plan must pass. Check returns its problems, or none. */
public interface ReceiptPlanRule {
    List<String> check(ReceiptPlan item);
}
