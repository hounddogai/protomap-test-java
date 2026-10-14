package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.List;

/** A rule a receipt assignment must pass. Check returns its problems, or none. */
public interface ReceiptAssignmentRule {
    List<String> check(ReceiptAssignment item);
}
