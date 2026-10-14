package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.List;

/** A rule a purchase card slot must pass. Check returns its problems, or none. */
public interface PurchaseCardSlotRule {
    List<String> check(PurchaseCardSlot item);
}
