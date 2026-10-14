package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedScenarioCycleAllowedCodeRule(List<String> allowed) implements WeightedScenarioCycleRule {
    @Override
    public List<String> check(WeightedScenarioCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
