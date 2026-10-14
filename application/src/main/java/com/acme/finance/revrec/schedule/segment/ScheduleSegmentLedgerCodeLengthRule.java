package com.acme.finance.revrec.schedule.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduleSegmentLedgerCodeLengthRule(int maxLength) implements ScheduleSegmentRule {
    @Override
    public List<String> check(ScheduleSegment item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
