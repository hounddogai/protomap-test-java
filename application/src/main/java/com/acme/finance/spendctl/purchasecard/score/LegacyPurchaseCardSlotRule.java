package com.acme.finance.spendctl.purchasecard.score;

import java.util.List;

/** A rule a legacy purchase card slot must pass. Check returns its problems, or none. */
public interface LegacyPurchaseCardSlotRule {
    List<String> check(LegacyPurchaseCardSlot item);
}
