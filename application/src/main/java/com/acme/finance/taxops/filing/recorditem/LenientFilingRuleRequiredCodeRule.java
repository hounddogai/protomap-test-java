package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public record LenientFilingRuleRequiredCodeRule(String message) implements LenientFilingRuleRule {
    @Override
    public List<String> check(LenientFilingRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
