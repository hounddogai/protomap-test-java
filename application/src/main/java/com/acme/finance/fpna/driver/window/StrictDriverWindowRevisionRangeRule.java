package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverWindowRevisionRangeRule(int min, int max) implements StrictDriverWindowRule {
    @Override
    public List<String> check(StrictDriverWindow item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
