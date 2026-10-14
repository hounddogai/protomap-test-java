package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLinePlanRequiredCodeRule(String message) implements WeightedCreditLinePlanRule {
    @Override
    public List<String> check(WeightedCreditLinePlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
