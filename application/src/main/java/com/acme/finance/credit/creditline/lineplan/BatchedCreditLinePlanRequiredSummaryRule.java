package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLinePlanRequiredSummaryRule(String message) implements BatchedCreditLinePlanRule {
    @Override
    public List<String> check(BatchedCreditLinePlan item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
