package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingTierBookingDateRangeRule(int min, int max) implements ManualFilingTierRule {
    @Override
    public List<String> check(ManualFilingTier item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
