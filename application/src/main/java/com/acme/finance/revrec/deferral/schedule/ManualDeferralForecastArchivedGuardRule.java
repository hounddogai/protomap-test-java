package com.acme.finance.revrec.deferral.schedule;

import java.util.ArrayList;
import java.util.List;

public record ManualDeferralForecastArchivedGuardRule(int limit) implements ManualDeferralForecastRule {
    @Override
    public List<String> check(ManualDeferralForecast item) {
        if (item.isArchived() && item.getTenorDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tenor days %s exceeds %s while archived", item.getTenorDays(), limit)));
        }
        return new ArrayList<>();
    }
}
