package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveSweepScoreNameLengthRule(int maxLength) implements AdaptiveSweepScoreRule {
    @Override
    public List<String> check(AdaptiveSweepScore item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
