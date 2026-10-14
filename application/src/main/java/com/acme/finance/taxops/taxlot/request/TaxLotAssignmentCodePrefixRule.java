package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxLotAssignmentCodePrefixRule(String prefix) implements TaxLotAssignmentRule {
    @Override
    public List<String> check(TaxLotAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
