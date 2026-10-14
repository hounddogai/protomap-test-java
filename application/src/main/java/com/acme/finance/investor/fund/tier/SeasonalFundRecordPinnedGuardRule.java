package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.List;

public record SeasonalFundRecordPinnedGuardRule(double limit) implements SeasonalFundRecordRule {
    @Override
    public List<String> check(SeasonalFundRecord item) {
        if (item.isPinned() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while pinned", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
