package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPeriodCloseRecordChecksumLengthRule(int maxLength) implements SeasonalPeriodCloseRecordRule {
    @Override
    public List<String> check(SeasonalPeriodCloseRecord item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
