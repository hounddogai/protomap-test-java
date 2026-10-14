package com.acme.finance.spendctl.receipt.review;

import java.util.List;

/** A rule a receipt summary must pass. Check returns its problems, or none. */
public interface ReceiptSummaryRule {
    List<String> check(ReceiptSummary item);
}
