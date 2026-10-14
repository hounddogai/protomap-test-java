package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record ScheduledWithholdingNoticeSequenceRangeRule(int min, int max) implements ScheduledWithholdingNoticeRule {
    @Override
    public List<String> check(ScheduledWithholdingNotice item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
