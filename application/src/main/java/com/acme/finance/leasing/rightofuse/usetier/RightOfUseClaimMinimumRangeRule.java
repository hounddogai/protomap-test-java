package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseClaimMinimumRangeRule(double min, double max) implements RightOfUseClaimRule {
    @Override
    public List<String> check(RightOfUseClaim item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
