package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverWindowPrincipalRangeRule(double min, double max) implements StrictDriverWindowRule {
    @Override
    public List<String> check(StrictDriverWindow item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
