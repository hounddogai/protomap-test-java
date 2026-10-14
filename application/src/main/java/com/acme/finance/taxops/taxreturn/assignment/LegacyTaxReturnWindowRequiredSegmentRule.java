package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnWindowRequiredSegmentRule(String message) implements LegacyTaxReturnWindowRule {
    @Override
    public List<String> check(LegacyTaxReturnWindow item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
