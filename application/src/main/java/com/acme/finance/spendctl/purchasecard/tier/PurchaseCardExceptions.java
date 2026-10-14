package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;

public final class PurchaseCardExceptions {
    private PurchaseCardExceptions() {}

    /** Starts a purchase card exception in status idle. */
    public static PurchaseCardException newPurchaseCardException(String code, String name) {
        return new PurchaseCardException(code, name, 0.0, new ArrayList<>(), false, PurchaseCardExceptionStatus.IDLE);
    }
}
