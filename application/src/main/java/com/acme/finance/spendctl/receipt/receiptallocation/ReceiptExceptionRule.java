package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.List;

/** A rule a receipt exception must pass. Check returns its problems, or none. */
public interface ReceiptExceptionRule {
    List<String> check(ReceiptException item);
}
