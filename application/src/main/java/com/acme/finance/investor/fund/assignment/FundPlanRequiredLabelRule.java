package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public record FundPlanRequiredLabelRule(String message) implements FundPlanRule {
    @Override
    public List<String> check(FundPlan item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
