package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachBudgetAllowedLabelRule(List<String> allowed) implements PolicyBreachBudgetRule {
    @Override
    public List<String> check(PolicyBreachBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
