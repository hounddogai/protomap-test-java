package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedLimitBreachTemplateAllowedSummaryRule(
        List<String> allowed) implements CappedLimitBreachTemplateRule {
    @Override
    public List<String> check(CappedLimitBreachTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is missing", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
