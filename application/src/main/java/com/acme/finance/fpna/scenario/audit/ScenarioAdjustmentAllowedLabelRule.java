package com.acme.finance.fpna.scenario.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScenarioAdjustmentAllowedLabelRule(List<String> allowed) implements ScenarioAdjustmentRule {
    @Override
    public List<String> check(ScenarioAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is missing", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
