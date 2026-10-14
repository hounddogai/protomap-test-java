package com.acme.finance.spendctl.receipt.baseline;

import java.util.List;

/** A rule a receipt slot must pass. Check returns its problems, or none. */
public interface ReceiptSlotRule {
    List<String> check(ReceiptSlot item);
}
