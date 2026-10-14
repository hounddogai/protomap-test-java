package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundSummaryRequiredNameRule(String message) implements FundSummaryRule {
    @Override
    public List<String> check(FundSummary item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
