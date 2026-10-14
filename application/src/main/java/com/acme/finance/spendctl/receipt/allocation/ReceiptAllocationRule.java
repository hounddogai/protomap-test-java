package com.acme.finance.spendctl.receipt.allocation;

import java.util.List;

/** A rule a receipt allocation must pass. Check returns its problems, or none. */
public interface ReceiptAllocationRule {
    List<String> check(ReceiptAllocation item);
}
