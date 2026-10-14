package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record LegacyCapitalCallForecastPinnedGuardRule(int limit) implements LegacyCapitalCallForecastRule {
    @Override
    public List<String> check(LegacyCapitalCallForecast item) {
        if (item.isPinned() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while pinned", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
