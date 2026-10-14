package com.acme.finance.investor.nav.budget;

public final class NavAdjustments {
    private NavAdjustments() {}

    /** Starts a nav adjustment in status proposed. */
    public static NavAdjustment newNavAdjustment(String code, String label) {
        return new NavAdjustment(code, label, 0.0, "", false, "", "", NavAdjustmentStatus.PROPOSED);
    }
}
