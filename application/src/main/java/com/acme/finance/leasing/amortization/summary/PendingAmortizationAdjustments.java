package com.acme.finance.leasing.amortization.summary;

public final class PendingAmortizationAdjustments {
    private PendingAmortizationAdjustments() {}

    /** Starts a pending amortization adjustment in status planned. */
    public static PendingAmortizationAdjustment newPendingAmortizationAdjustment(String code, String title) {
        return new PendingAmortizationAdjustment(code, title, 0, 0, 0, 0, PendingAmortizationAdjustmentStatus.PLANNED);
    }
}
