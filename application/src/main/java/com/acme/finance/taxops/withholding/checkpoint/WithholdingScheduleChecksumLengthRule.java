package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingScheduleChecksumLengthRule(int maxLength) implements WithholdingScheduleRule {
    @Override
    public List<String> check(WithholdingSchedule item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
