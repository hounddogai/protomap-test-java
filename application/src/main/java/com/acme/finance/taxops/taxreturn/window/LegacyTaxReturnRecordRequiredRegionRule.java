package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnRecordRequiredRegionRule(String message) implements LegacyTaxReturnRecordRule {
    @Override
    public List<String> check(LegacyTaxReturnRecord item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
