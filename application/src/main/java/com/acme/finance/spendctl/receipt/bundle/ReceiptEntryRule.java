package com.acme.finance.spendctl.receipt.bundle;

import java.util.List;

/** A rule a receipt entry must pass. Check returns its problems, or none. */
public interface ReceiptEntryRule {
    List<String> check(ReceiptEntry item);
}
