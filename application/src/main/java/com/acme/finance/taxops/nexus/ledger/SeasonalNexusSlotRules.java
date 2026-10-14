package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalNexusSlotRules {
    private SeasonalNexusSlotRules() {}

    public static SeasonalNexusSlotValidator defaultSeasonalNexusSlotValidator() {
        return new SeasonalNexusSlotValidator(
                new ArrayList<>(List.of(
                        new SeasonalNexusSlotRequiredNameRule("seasonal nexus slot needs an entry"),
                        new SeasonalNexusSlotCostCenterLengthRule(16),
                        new SeasonalNexusSlotRequiredCodeRule("seasonal nexus slot needs a value"),
                        new SeasonalNexusSlotThresholdRangeRule(1.2, 1160.9))));
    }
}
