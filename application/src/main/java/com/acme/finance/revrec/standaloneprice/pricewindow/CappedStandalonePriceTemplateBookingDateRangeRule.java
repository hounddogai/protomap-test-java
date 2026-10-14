package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record CappedStandalonePriceTemplateBookingDateRangeRule(
        int min,
        int max) implements CappedStandalonePriceTemplateRule {
    @Override
    public List<String> check(CappedStandalonePriceTemplate item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
