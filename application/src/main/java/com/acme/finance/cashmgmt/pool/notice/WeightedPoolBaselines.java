package com.acme.finance.cashmgmt.pool.notice;

public final class WeightedPoolBaselines {
    private WeightedPoolBaselines() {}

    /** Starts a weighted pool baseline in status draft. */
    public static WeightedPoolBaseline newWeightedPoolBaseline(String code, String title) {
        return new WeightedPoolBaseline(code, title, 0.0, "", "", "", WeightedPoolBaselineStatus.DRAFT);
    }
}
