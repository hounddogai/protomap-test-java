package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;

public final class StatutoryReturnTargets {
    private StatutoryReturnTargets() {}

    /** Starts a statutory return target in status open. */
    public static StatutoryReturnTarget newStatutoryReturnTarget(String code, String title) {
        return new StatutoryReturnTarget(
                code,
                title,
                0,
                "",
                new ArrayList<>(),
                0.0,
                0,
                false,
                StatutoryReturnTargetStatus.OPEN);
    }
}
