package com.acme.finance.fpna.scenario.template;

import java.util.ArrayList;
import java.util.List;

public record ScenarioRequestRequiredCountryRule(String message) implements ScenarioRequestRule {
    @Override
    public List<String> check(ScenarioRequest item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
