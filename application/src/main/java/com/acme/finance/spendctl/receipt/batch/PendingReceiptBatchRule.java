package com.acme.finance.spendctl.receipt.batch;

import java.util.List;

/** A rule a pending receipt batch must pass. Check returns its problems, or none. */
public interface PendingReceiptBatchRule {
    List<String> check(PendingReceiptBatch item);
}
