package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record GlobalFundVarianceRequiredLabelRule(String message) implements GlobalFundVarianceRule {
    @Override
    public List<String> check(GlobalFundVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
