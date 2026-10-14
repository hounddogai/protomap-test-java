package com.acme.finance.fpna.scenario.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScenarioSlotNameLengthRule(int maxLength) implements ScenarioSlotRule {
    @Override
    public List<String> check(ScenarioSlot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
