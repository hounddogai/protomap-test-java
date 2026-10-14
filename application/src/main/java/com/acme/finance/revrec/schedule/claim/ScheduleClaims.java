package com.acme.finance.revrec.schedule.claim;

public final class ScheduleClaims {
    private ScheduleClaims() {}

    /** Starts a schedule claim in status planned. */
    public static ScheduleClaim newScheduleClaim(String code, String title) {
        return new ScheduleClaim(code, title, "", "", "", false, 0.0, "", 0, ScheduleClaimStatus.PLANNED);
    }
}
