package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioWindowAllowedCodeRule(List<String> allowed) implements DefaultScenarioWindowRule {
    @Override
    public List<String> check(DefaultScenarioWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
