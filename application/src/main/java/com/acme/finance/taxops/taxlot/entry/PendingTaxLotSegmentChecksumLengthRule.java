package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotSegmentChecksumLengthRule(int maxLength) implements PendingTaxLotSegmentRule {
    @Override
    public List<String> check(PendingTaxLotSegment item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
