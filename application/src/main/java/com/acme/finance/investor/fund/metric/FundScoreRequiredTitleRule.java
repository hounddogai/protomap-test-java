package com.acme.finance.investor.fund.metric;

import java.util.ArrayList;
import java.util.List;

public record FundScoreRequiredTitleRule(String message) implements FundScoreRule {
    @Override
    public List<String> check(FundScore item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
