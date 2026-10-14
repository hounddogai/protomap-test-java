package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;

public final class VarianceOverrides {
    private VarianceOverrides() {}

    /** Starts a variance override in status draft. */
    public static VarianceOverride newVarianceOverride(String code, String title) {
        return new VarianceOverride(code, title, 0.0, "", new ArrayList<>(), "", 0.0, VarianceOverrideStatus.DRAFT);
    }
}
