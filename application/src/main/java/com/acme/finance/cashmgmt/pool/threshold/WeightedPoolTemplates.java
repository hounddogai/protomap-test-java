package com.acme.finance.cashmgmt.pool.threshold;

public final class WeightedPoolTemplates {
    private WeightedPoolTemplates() {}

    /** Starts a weighted pool template in status new. */
    public static WeightedPoolTemplate newWeightedPoolTemplate(String code, String label) {
        return new WeightedPoolTemplate(code, label, 0.0, "", "", "", "", 0.0, 0, WeightedPoolTemplateStatus.NEW);
    }
}
