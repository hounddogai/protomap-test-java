package com.acme.finance.closeops.accrual.estimate;

import java.util.ArrayList;
import java.util.List;

public record AccrualSegmentChecksumLengthRule(int maxLength) implements AccrualSegmentRule {
    @Override
    public List<String> check(AccrualSegment item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
