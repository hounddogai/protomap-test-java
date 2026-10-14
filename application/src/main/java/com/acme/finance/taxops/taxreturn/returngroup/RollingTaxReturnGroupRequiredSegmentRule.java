package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record RollingTaxReturnGroupRequiredSegmentRule(String message) implements RollingTaxReturnGroupRule {
    @Override
    public List<String> check(RollingTaxReturnGroup item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
