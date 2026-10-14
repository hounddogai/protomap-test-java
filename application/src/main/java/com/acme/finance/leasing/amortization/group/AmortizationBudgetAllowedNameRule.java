package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationBudgetAllowedNameRule(List<String> allowed) implements AmortizationBudgetRule {
    @Override
    public List<String> check(AmortizationBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is unknown", item.getName())));
        }
        return new ArrayList<>();
    }
}
