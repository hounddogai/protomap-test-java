package com.acme.finance.spendctl.receipt.receiptallocation;

import java.util.List;

/** A rule a legacy receipt allocation must pass. Check returns its problems, or none. */
public interface LegacyReceiptAllocationRule {
    List<String> check(LegacyReceiptAllocation item);
}
