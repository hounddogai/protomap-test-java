package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScenarioSlotQuantityRangeRule(int min, int max) implements ScenarioSlotRule {
    @Override
    public List<String> check(ScenarioSlot item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
