package com.acme.finance.fpna.variance.forecast;

import java.util.ArrayList;

public final class VarianceItems {
    private VarianceItems() {}

    /** Starts a variance item in status draft. */
    public static VarianceItem newVarianceItem(String code, String label) {
        return new VarianceItem(code, label, 0.0, 0, new ArrayList<>(), "", 0.0, VarianceItemStatus.DRAFT);
    }
}
