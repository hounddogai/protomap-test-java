package com.acme.finance.spendctl.receipt.draft;

import java.util.List;

/** A rule a pending receipt allocation must pass. Check returns its problems, or none. */
public interface PendingReceiptAllocationRule {
    List<String> check(PendingReceiptAllocation item);
}
