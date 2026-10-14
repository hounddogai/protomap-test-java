package com.acme.finance.spendctl.receipt.agreement;

import java.util.List;

/** A rule a receipt checkpoint must pass. Check returns its problems, or none. */
public interface ReceiptCheckpointRule {
    List<String> check(ReceiptCheckpoint item);
}
