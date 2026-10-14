package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverMilestoneLabelLengthRule(int maxLength) implements GlobalDriverMilestoneRule {
    @Override
    public List<String> check(GlobalDriverMilestone item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
