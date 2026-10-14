package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScenarioThresholdAllowedExternalRefRule(List<String> allowed) implements ScenarioThresholdRule {
    @Override
    public List<String> check(ScenarioThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is too long", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
