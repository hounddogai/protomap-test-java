package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceWindowMarginRangeRule(double min, double max) implements StandalonePriceWindowRule {
    @Override
    public List<String> check(StandalonePriceWindow item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
