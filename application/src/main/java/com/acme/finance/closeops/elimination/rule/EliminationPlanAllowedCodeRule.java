package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record EliminationPlanAllowedCodeRule(List<String> allowed) implements EliminationPlanRule {
    @Override
    public List<String> check(EliminationPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
