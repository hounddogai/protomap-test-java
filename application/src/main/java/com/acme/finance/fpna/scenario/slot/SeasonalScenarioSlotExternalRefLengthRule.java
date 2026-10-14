package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScenarioSlotExternalRefLengthRule(int maxLength) implements SeasonalScenarioSlotRule {
    @Override
    public List<String> check(SeasonalScenarioSlot item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
