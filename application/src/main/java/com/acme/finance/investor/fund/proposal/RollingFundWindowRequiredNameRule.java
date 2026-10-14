package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public record RollingFundWindowRequiredNameRule(String message) implements RollingFundWindowRule {
    @Override
    public List<String> check(RollingFundWindow item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
