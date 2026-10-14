package com.acme.finance.fpna.scenario.scenariobundle;

import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioBatchRequiredChannelRule(String message) implements RegionalScenarioBatchRule {
    @Override
    public List<String> check(RegionalScenarioBatch item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
