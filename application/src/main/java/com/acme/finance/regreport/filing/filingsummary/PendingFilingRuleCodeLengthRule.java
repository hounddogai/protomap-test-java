package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingRuleCodeLengthRule(int maxLength) implements PendingFilingRuleRule {
    @Override
    public List<String> check(PendingFilingRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
