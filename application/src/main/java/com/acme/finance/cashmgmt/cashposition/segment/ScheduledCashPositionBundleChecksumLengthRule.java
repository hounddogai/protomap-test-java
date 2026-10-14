package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionBundleChecksumLengthRule(int maxLength) implements ScheduledCashPositionBundleRule {
    @Override
    public List<String> check(ScheduledCashPositionBundle item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
