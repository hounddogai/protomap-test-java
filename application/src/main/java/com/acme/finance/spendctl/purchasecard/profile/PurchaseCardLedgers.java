package com.acme.finance.spendctl.purchasecard.profile;

import java.util.HashMap;

public final class PurchaseCardLedgers {
    private PurchaseCardLedgers() {}

    /** Starts a purchase card ledger in status planned. */
    public static PurchaseCardLedger newPurchaseCardLedger(String code, String name) {
        return new PurchaseCardLedger(code, name, new HashMap<>(), "", "", 0.0, PurchaseCardLedgerStatus.PLANNED);
    }
}
