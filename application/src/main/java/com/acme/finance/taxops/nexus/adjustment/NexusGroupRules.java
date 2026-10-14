package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class NexusGroupRules {
    private NexusGroupRules() {}

    public static NexusGroupValidator defaultNexusGroupValidator() {
        return new NexusGroupValidator(
                new ArrayList<>(List.of(
                        new NexusGroupAmountRangeRule(7.2, 1426.0),
                        new NexusGroupPinnedGuardRule(3.7),
                        new NexusGroupPhoneLengthRule(120),
                        new NexusGroupRequiredCurrencyRule("nexus group needs an entry"),
                        new NexusGroupCurrencyLengthRule(32),
                        new NexusGroupLabelLengthRule(86400))));
    }
}
