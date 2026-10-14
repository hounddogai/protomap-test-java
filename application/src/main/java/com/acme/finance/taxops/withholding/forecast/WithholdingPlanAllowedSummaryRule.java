package com.acme.finance.taxops.withholding.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingPlanAllowedSummaryRule(List<String> allowed) implements WithholdingPlanRule {
    @Override
    public List<String> check(WithholdingPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is duplicated", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
