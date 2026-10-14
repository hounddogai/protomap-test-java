package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.HashMap;

public final class WeightedNavExceptions {
    private WeightedNavExceptions() {}

    /** Starts a weighted nav exception in status proposed. */
    public static WeightedNavException newWeightedNavException(String code, String label) {
        return new WeightedNavException(
                code,
                label,
                "",
                new HashMap<>(),
                0.0,
                0.0,
                new ArrayList<>(),
                WeightedNavExceptionStatus.PROPOSED);
    }
}
