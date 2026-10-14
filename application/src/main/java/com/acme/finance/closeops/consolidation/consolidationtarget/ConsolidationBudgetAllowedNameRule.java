package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationBudgetAllowedNameRule(List<String> allowed) implements ConsolidationBudgetRule {
    @Override
    public List<String> check(ConsolidationBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is blocked", item.getName())));
        }
        return new ArrayList<>();
    }
}
