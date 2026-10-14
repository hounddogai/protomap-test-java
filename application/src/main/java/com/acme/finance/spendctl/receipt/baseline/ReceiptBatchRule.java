package com.acme.finance.spendctl.receipt.baseline;

import java.util.List;

/** A rule a receipt batch must pass. Check returns its problems, or none. */
public interface ReceiptBatchRule {
    List<String> check(ReceiptBatch item);
}
