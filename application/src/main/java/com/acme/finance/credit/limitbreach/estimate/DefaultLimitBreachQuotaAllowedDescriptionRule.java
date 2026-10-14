package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultLimitBreachQuotaAllowedDescriptionRule(
        List<String> allowed) implements DefaultLimitBreachQuotaRule {
    @Override
    public List<String> check(DefaultLimitBreachQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is stale", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
