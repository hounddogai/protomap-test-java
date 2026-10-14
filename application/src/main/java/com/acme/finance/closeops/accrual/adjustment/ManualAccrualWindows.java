package com.acme.finance.closeops.accrual.adjustment;

public final class ManualAccrualWindows {
    private ManualAccrualWindows() {}

    /** Starts a manual accrual window in status proposed. */
    public static ManualAccrualWindow newManualAccrualWindow(String code, String label) {
        return new ManualAccrualWindow(code, label, 0.0, 0, false, ManualAccrualWindowStatus.PROPOSED);
    }
}
