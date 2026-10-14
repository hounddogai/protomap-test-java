package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public record RenewalRuleRequiredCodeRule(String message) implements RenewalRuleRule {
    @Override
    public List<String> check(RenewalRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
