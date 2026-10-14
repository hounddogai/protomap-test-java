package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record BatchedFundPlanRequiredCodeRule(String message) implements BatchedFundPlanRule {
    @Override
    public List<String> check(BatchedFundPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
