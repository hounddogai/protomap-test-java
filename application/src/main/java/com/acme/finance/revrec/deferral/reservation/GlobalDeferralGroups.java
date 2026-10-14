package com.acme.finance.revrec.deferral.reservation;

public final class GlobalDeferralGroups {
    private GlobalDeferralGroups() {}

    /** Starts a global deferral group in status new. */
    public static GlobalDeferralGroup newGlobalDeferralGroup(String code, String label) {
        return new GlobalDeferralGroup(
                code,
                label,
                "",
                "",
                0,
                "",
                false,
                "",
                "",
                0.0,
                "",
                GlobalDeferralGroupStatus.NEW);
    }
}
