package com.acme.finance.spendctl.receipt.receiptquota;

import java.util.List;

/** A rule a receipt request must pass. Check returns its problems, or none. */
public interface ReceiptRequestRule {
    List<String> check(ReceiptRequest item);
}
