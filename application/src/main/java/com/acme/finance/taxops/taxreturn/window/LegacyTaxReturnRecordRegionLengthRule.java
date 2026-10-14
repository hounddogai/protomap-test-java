package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnRecordRegionLengthRule(int maxLength) implements LegacyTaxReturnRecordRule {
    @Override
    public List<String> check(LegacyTaxReturnRecord item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
