package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.List;

/** A rule a receipt record must pass. Check returns its problems, or none. */
public interface ReceiptRecordRule {
    List<String> check(ReceiptRecord item);
}
