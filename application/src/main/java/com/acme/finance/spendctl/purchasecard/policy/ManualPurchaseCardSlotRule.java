package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;

/** A rule a manual purchase card slot must pass. Check returns its problems, or none. */
public interface ManualPurchaseCardSlotRule {
    List<String> check(ManualPurchaseCardSlot item);
}
