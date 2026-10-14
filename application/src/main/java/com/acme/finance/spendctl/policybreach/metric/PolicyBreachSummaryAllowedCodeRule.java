package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachSummaryAllowedCodeRule(List<String> allowed) implements PolicyBreachSummaryRule {
    @Override
    public List<String> check(PolicyBreachSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
