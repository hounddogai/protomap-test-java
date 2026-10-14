package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantDigestCapacityRangeRule(int min, int max) implements ManualCovenantDigestRule {
    @Override
    public List<String> check(ManualCovenantDigest item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
