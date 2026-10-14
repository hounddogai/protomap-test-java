package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public record LenientRightOfUseTierDurationMinutesRangeRule(int min, int max) implements LenientRightOfUseTierRule {
    @Override
    public List<String> check(LenientRightOfUseTier item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
