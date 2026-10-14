package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachRuleAllowedNameRule(List<String> allowed) implements PolicyBreachRuleRule {
    @Override
    public List<String> check(PolicyBreachRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is too long", item.getName())));
        }
        return new ArrayList<>();
    }
}
