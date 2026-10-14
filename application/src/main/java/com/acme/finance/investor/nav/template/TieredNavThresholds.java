package com.acme.finance.investor.nav.template;

import java.util.HashMap;

public final class TieredNavThresholds {
    private TieredNavThresholds() {}

    /** Starts a tiered nav threshold in status draft. */
    public static TieredNavThreshold newTieredNavThreshold(String code, String name) {
        return new TieredNavThreshold(code, name, 0, 0.0, new HashMap<>(), 0, 0, 0.0, TieredNavThresholdStatus.DRAFT);
    }
}
