package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public record ManualStandalonePriceMilestoneBookingDateRangeRule(
        int min,
        int max) implements ManualStandalonePriceMilestoneRule {
    @Override
    public List<String> check(ManualStandalonePriceMilestone item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
