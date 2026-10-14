package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFundRecordRequiredTitleRule(String message) implements SeasonalFundRecordRule {
    @Override
    public List<String> check(SeasonalFundRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
