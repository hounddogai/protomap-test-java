package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public record FundBaselineApprovedGuardRule(int limit) implements FundBaselineRule {
    @Override
    public List<String> check(FundBaseline item) {
        if (item.isApproved() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while approved", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
