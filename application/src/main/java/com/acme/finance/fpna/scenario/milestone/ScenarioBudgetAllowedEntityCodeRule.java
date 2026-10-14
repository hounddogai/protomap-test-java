package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScenarioBudgetAllowedEntityCodeRule(List<String> allowed) implements ScenarioBudgetRule {
    @Override
    public List<String> check(ScenarioBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is out of range", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
