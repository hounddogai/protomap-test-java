package com.acme.finance.fpna.scenario.bundle;

import java.util.ArrayList;
import java.util.List;

public record ScenarioBundleCodeLengthRule(int maxLength) implements ScenarioBundleRule {
    @Override
    public List<String> check(ScenarioBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
