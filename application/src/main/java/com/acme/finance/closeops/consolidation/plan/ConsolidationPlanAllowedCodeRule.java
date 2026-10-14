package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationPlanAllowedCodeRule(List<String> allowed) implements ConsolidationPlanRule {
    @Override
    public List<String> check(ConsolidationPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
