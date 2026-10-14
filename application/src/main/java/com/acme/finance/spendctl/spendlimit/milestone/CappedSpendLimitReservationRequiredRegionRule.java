package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public record CappedSpendLimitReservationRequiredRegionRule(String message) implements CappedSpendLimitReservationRule {
    @Override
    public List<String> check(CappedSpendLimitReservation item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
