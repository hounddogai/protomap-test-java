package com.acme.finance.fpna.variance.variancethreshold;

public final class CappedVarianceItems {
    private CappedVarianceItems() {}

    /** Starts a capped variance item in status created. */
    public static CappedVarianceItem newCappedVarianceItem(String code, String name) {
        return new CappedVarianceItem(code, name, "", "", 0, 0, 0.0, 0, 0.0, "", CappedVarianceItemStatus.CREATED);
    }
}
