package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.List;

public record StrictLimitBreachAgreementCreatedAtRangeRule(int min, int max) implements StrictLimitBreachAgreementRule {
    @Override
    public List<String> check(StrictLimitBreachAgreement item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
