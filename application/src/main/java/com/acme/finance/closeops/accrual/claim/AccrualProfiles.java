package com.acme.finance.closeops.accrual.claim;

public final class AccrualProfiles {
    private AccrualProfiles() {}

    /** Starts a accrual profile in status planned. */
    public static AccrualProfile newAccrualProfile(String code, String name) {
        return new AccrualProfile(code, name, "", 0.0, 0, 0.0, 0.0, AccrualProfileStatus.PLANNED);
    }
}
