package com.acme.finance.credit.creditline.audit;

public final class PendingCreditLineWindows {
    private PendingCreditLineWindows() {}

    /** Starts a pending credit line window in status planned. */
    public static PendingCreditLineWindow newPendingCreditLineWindow(String code, String title) {
        return new PendingCreditLineWindow(code, title, 0, "", 0, 0.0, PendingCreditLineWindowStatus.PLANNED);
    }
}
