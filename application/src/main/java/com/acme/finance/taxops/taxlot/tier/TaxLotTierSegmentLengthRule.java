package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;

public record TaxLotTierSegmentLengthRule(int maxLength) implements TaxLotTierRule {
    @Override
    public List<String> check(TaxLotTier item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
