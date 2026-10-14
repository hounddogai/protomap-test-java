package com.acme.finance.closeops.accrual.manifest;

public final class AccrualBaselines {
    private AccrualBaselines() {}

    /** Starts a accrual baseline in status planned. */
    public static AccrualBaseline newAccrualBaseline(String code, String name) {
        return new AccrualBaseline(code, name, 0.0, 0.0, 0, "", "", 0.0, "", "", AccrualBaselineStatus.PLANNED);
    }
}
