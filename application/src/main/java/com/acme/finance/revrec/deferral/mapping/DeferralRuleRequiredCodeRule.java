package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public record DeferralRuleRequiredCodeRule(String message) implements DeferralRuleRule {
    @Override
    public List<String> check(DeferralRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
