package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public record FundWindowActiveGuardRule(int limit) implements FundWindowRule {
    @Override
    public List<String> check(FundWindow item) {
        if (item.isActive() && item.getTenorDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tenor days %s exceeds %s while active", item.getTenorDays(), limit)));
        }
        return new ArrayList<>();
    }
}
