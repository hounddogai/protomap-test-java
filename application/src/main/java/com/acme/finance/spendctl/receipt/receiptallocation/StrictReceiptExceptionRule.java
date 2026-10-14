package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.List;

/** A rule a strict receipt exception must pass. Check returns its problems, or none. */
public interface StrictReceiptExceptionRule {
    List<String> check(StrictReceiptException item);
}
