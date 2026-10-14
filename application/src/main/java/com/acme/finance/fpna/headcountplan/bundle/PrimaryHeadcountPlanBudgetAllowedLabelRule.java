package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryHeadcountPlanBudgetAllowedLabelRule(
        List<String> allowed) implements PrimaryHeadcountPlanBudgetRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is out of range", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
