package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.List;

/** A rule a fallback receipt budget must pass. Check returns its problems, or none. */
public interface FallbackReceiptBudgetRule {
    List<String> check(FallbackReceiptBudget item);
}
