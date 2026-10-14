package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record CappedStandalonePriceTemplateStartsAtRangeRule(
        int min,
        int max) implements CappedStandalonePriceTemplateRule {
    @Override
    public List<String> check(CappedStandalonePriceTemplate item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
