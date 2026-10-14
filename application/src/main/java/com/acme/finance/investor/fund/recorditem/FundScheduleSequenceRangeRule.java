package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FundScheduleSequenceRangeRule(int min, int max) implements FundScheduleRule {
    @Override
    public List<String> check(FundSchedule item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
