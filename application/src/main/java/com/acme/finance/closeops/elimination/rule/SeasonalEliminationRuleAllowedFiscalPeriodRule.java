package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalEliminationRuleAllowedFiscalPeriodRule(
        List<String> allowed) implements SeasonalEliminationRuleRule {
    @Override
    public List<String> check(SeasonalEliminationRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is duplicated", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
