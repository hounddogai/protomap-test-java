package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record JournalNoticeTenorDaysRangeRule(int min, int max) implements JournalNoticeRule {
    @Override
    public List<String> check(JournalNotice item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
