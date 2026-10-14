package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;

public final class DeferralGroups {
    private DeferralGroups() {}

    /** Starts a deferral group in status idle. */
    public static DeferralGroup newDeferralGroup(String code, String name) {
        return new DeferralGroup(code, name, false, "", "", new ArrayList<>(), 0, DeferralGroupStatus.IDLE);
    }
}
