package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalScenarioSlotRules {
    private SeasonalScenarioSlotRules() {}

    public static SeasonalScenarioSlotValidator defaultSeasonalScenarioSlotValidator() {
        return new SeasonalScenarioSlotValidator(
                new ArrayList<>(List.of(
                        new SeasonalScenarioSlotMinimumRangeRule(1.2, 3056.3),
                        new SeasonalScenarioSlotExternalRefLengthRule(80),
                        new SeasonalScenarioSlotExposureRangeRule(5.7, 838.5))));
    }
}
