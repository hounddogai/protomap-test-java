package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotSegmentCodeLengthRule(int maxLength) implements PendingTaxLotSegmentRule {
    @Override
    public List<String> check(PendingTaxLotSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
