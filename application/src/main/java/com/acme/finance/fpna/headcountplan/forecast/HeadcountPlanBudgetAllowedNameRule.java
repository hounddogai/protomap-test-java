package com.acme.finance.fpna.headcountplan.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBudgetAllowedNameRule(List<String> allowed) implements HeadcountPlanBudgetRule {
    @Override
    public List<String> check(HeadcountPlanBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is below minimum", item.getName())));
        }
        return new ArrayList<>();
    }
}
