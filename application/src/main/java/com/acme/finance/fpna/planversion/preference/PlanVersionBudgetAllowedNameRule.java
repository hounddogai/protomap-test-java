package com.acme.finance.fpna.planversion.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PlanVersionBudgetAllowedNameRule(List<String> allowed) implements PlanVersionBudgetRule {
    @Override
    public List<String> check(PlanVersionBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is out of range", item.getName())));
        }
        return new ArrayList<>();
    }
}
