package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionOverrideRules {
    private ProvisionOverrideRules() {}

    public static ProvisionOverrideValidator defaultProvisionOverrideValidator() {
        return new ProvisionOverrideValidator(
                new ArrayList<>(List.of(
                        new ProvisionOverrideCeilingRangeRule(2.8, 4753.2),
                        new ProvisionOverrideCodePrefixRule("X"),
                        new ProvisionOverrideStartsAtRangeRule(32, 80),
                        new ProvisionOverrideFloorValueRangeRule(0.9, 5001.5))));
    }
}
