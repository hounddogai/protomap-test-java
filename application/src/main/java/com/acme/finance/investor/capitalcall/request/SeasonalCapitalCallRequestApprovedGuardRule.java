package com.acme.finance.investor.capitalcall.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCapitalCallRequestApprovedGuardRule(double limit) implements SeasonalCapitalCallRequestRule {
    @Override
    public List<String> check(SeasonalCapitalCallRequest item) {
        if (item.isApproved() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ratio %s exceeds %s while approved", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
