package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitRuleAllowedCountryRule(List<String> allowed) implements WeightedSpendLimitRuleRule {
    @Override
    public List<String> check(WeightedSpendLimitRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is inconsistent", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
