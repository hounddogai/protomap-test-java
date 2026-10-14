package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.List;

/** A rule a purchase card draft must pass. Check returns its problems, or none. */
public interface PurchaseCardDraftRule {
    List<String> check(PurchaseCardDraft item);
}
