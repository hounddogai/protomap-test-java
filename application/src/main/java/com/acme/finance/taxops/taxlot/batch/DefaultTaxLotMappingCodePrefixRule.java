package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultTaxLotMappingCodePrefixRule(String prefix) implements DefaultTaxLotMappingRule {
    @Override
    public List<String> check(DefaultTaxLotMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
