package com.acme.finance.spendctl.purchasecard.schedule;

public final class PurchaseCardRules {
    private PurchaseCardRules() {}

    /** Starts a purchase card rule in status planned. */
    public static PurchaseCardRule newPurchaseCardRule(String code, String title) {
        return new PurchaseCardRule(code, title, "", "", 0.0, false, 0.0, 0, PurchaseCardRuleStatus.PLANNED);
    }
}
