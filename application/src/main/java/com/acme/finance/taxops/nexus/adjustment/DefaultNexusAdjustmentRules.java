package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class DefaultNexusAdjustmentRules {
    private DefaultNexusAdjustmentRules() {}

    public static DefaultNexusAdjustmentValidator defaultDefaultNexusAdjustmentValidator() {
        return new DefaultNexusAdjustmentValidator(
                new ArrayList<>(List.of(
                        new DefaultNexusAdjustmentAllowedChannelRule(new ArrayList<>(List.of("seasonal", "primary", "legacy"))),
                        new DefaultNexusAdjustmentRequiredChannelRule("default nexus adjustment needs this field"),
                        new DefaultNexusAdjustmentNameLengthRule(16),
                        new DefaultNexusAdjustmentRequiredNameRule("default nexus adjustment needs a value"),
                        new DefaultNexusAdjustmentUnitLengthRule(3600))));
    }
}
