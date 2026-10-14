package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScenarioSlotRequiredCurrencyRule(String message) implements ScenarioSlotRule {
    @Override
    public List<String> check(ScenarioSlot item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
