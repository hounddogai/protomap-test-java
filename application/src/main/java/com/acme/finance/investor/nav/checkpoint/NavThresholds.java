package com.acme.finance.investor.nav.checkpoint;

import java.util.HashMap;

public final class NavThresholds {
    private NavThresholds() {}

    /** Starts a nav threshold in status draft. */
    public static NavThreshold newNavThreshold(String code, String title) {
        return new NavThreshold(code, title, 0, new HashMap<>(), "", 0, "", 0, 0.0, 0.0, NavThresholdStatus.DRAFT);
    }
}
