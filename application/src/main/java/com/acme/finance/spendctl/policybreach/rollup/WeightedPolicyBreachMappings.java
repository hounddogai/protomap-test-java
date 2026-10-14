package com.acme.finance.spendctl.policybreach.rollup;

public final class WeightedPolicyBreachMappings {
    private WeightedPolicyBreachMappings() {}

    /** Starts a weighted policy breach mapping in status requested. */
    public static WeightedPolicyBreachMapping newWeightedPolicyBreachMapping(String code, String label) {
        return new WeightedPolicyBreachMapping(
                code,
                label,
                "",
                0.0,
                0,
                "",
                0.0,
                "",
                WeightedPolicyBreachMappingStatus.REQUESTED);
    }
}
