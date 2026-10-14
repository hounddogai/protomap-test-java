package com.acme.finance.investor.capitalcall.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveCapitalCallBudgetAllowedFiscalPeriodRule(
        List<String> allowed) implements AdaptiveCapitalCallBudgetRule {
    @Override
    public List<String> check(AdaptiveCapitalCallBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is out of range", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
