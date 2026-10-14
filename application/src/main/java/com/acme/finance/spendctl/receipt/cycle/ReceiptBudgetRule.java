package com.acme.finance.spendctl.receipt.cycle;

import java.util.List;

/** A rule a receipt budget must pass. Check returns its problems, or none. */
public interface ReceiptBudgetRule {
    List<String> check(ReceiptBudget item);
}
