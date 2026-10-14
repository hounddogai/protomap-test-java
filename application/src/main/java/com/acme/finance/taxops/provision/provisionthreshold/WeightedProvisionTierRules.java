package com.acme.finance.taxops.provision.provisionthreshold;

import java.util.ArrayList;
import java.util.List;

public final class WeightedProvisionTierRules {
    private WeightedProvisionTierRules() {}

    public static WeightedProvisionTierValidator defaultWeightedProvisionTierValidator() {
        return new WeightedProvisionTierValidator(
                new ArrayList<>(List.of(
                        new WeightedProvisionTierCategoryLengthRule(64),
                        new WeightedProvisionTierRequiredEntityCodeRule("weighted provision tier needs this field"),
                        new WeightedProvisionTierLabelLengthRule(64),
                        new WeightedProvisionTierCodeLengthRule(32),
                        new WeightedProvisionTierRequiredLabelRule("weighted provision tier needs this field"))));
    }
}
