package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionTierRules {
    private ProvisionTierRules() {}

    public static ProvisionTierValidator defaultProvisionTierValidator() {
        return new ProvisionTierValidator(
                new ArrayList<>(List.of(
                        new ProvisionTierTitleLengthRule(86400),
                        new ProvisionTierRequiredSummaryRule("provision tier needs this field"),
                        new ProvisionTierCodePrefixRule("X"))));
    }
}
