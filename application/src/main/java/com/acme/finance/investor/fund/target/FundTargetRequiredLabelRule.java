package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public record FundTargetRequiredLabelRule(String message) implements FundTargetRule {
    @Override
    public List<String> check(FundTarget item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
