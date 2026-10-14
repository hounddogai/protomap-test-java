package com.acme.finance.spendctl.purchasecard.profile;

import java.util.List;

/** A rule a purchase card ledger must pass. Check returns its problems, or none. */
public interface PurchaseCardLedgerRule {
    List<String> check(PurchaseCardLedger item);
}
