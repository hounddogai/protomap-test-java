package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseMappingStartsAtRangeRule(int min, int max) implements RightOfUseMappingRule {
    @Override
    public List<String> check(RightOfUseMapping item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
