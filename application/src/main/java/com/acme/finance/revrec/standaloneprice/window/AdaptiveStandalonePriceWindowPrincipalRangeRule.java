package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceWindowPrincipalRangeRule(
        double min,
        double max) implements AdaptiveStandalonePriceWindowRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceWindow item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
