package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalFundRecordAllowedSummaryRule(List<String> allowed) implements SeasonalFundRecordRule {
    @Override
    public List<String> check(SeasonalFundRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is above maximum", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
