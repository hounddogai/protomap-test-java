package com.acme.finance.credit.creditline.linegroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CreditLineBudgetAllowedSummaryRule(List<String> allowed) implements CreditLineBudgetRule {
    @Override
    public List<String> check(CreditLineBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is inconsistent", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
