package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record LenientNavNoticeCapacityRangeRule(int min, int max) implements LenientNavNoticeRule {
    @Override
    public List<String> check(LenientNavNotice item) {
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
