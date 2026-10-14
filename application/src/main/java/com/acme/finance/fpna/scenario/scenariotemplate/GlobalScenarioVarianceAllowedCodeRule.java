package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalScenarioVarianceAllowedCodeRule(List<String> allowed) implements GlobalScenarioVarianceRule {
    @Override
    public List<String> check(GlobalScenarioVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
