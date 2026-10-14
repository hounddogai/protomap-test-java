package com.acme.finance.fpna.scenario.scenariobundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalScenarioBatchAllowedTitleRule(List<String> allowed) implements RegionalScenarioBatchRule {
    @Override
    public List<String> check(RegionalScenarioBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is inconsistent", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
