package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BillingRuleAllowedCodeRule(List<String> allowed) implements BillingRuleRule {
    @Override
    public List<String> check(BillingRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
