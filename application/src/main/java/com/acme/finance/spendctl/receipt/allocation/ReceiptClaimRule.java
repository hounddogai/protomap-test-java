package com.acme.finance.spendctl.receipt.allocation;

import java.util.List;

/** A rule a receipt claim must pass. Check returns its problems, or none. */
public interface ReceiptClaimRule {
    List<String> check(ReceiptClaim item);
}
