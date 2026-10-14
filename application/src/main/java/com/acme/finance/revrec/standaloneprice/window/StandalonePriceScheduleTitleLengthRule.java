package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceScheduleTitleLengthRule(int maxLength) implements StandalonePriceScheduleRule {
    @Override
    public List<String> check(StandalonePriceSchedule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
