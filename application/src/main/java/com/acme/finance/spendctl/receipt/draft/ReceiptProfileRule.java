package com.acme.finance.spendctl.receipt.draft;

import java.util.List;

/** A rule a receipt profile must pass. Check returns its problems, or none. */
public interface ReceiptProfileRule {
    List<String> check(ReceiptProfile item);
}
