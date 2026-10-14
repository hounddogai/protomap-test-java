package com.acme.finance.investor.distribution.slot;

import java.util.ArrayList;
import java.util.List;

public record DistributionScheduleCurrencyLengthRule(int maxLength) implements DistributionScheduleRule {
    @Override
    public List<String> check(DistributionSchedule item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
