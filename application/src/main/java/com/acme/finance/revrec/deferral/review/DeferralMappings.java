package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;

public final class DeferralMappings {
    private DeferralMappings() {}

    /** Starts a deferral mapping in status open. */
    public static DeferralMapping newDeferralMapping(String code, String label) {
        return new DeferralMapping(code, label, new ArrayList<>(), 0, 0.0, 0, "", DeferralMappingStatus.OPEN);
    }
}
