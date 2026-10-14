package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public record CreditLinePlanLabelLengthRule(int maxLength) implements CreditLinePlanRule {
    @Override
    public List<String> check(CreditLinePlan item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
