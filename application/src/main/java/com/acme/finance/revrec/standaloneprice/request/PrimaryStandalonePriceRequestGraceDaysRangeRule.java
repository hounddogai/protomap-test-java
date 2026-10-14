package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceRequestGraceDaysRangeRule(
        int min,
        int max) implements PrimaryStandalonePriceRequestRule {
    @Override
    public List<String> check(PrimaryStandalonePriceRequest item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
