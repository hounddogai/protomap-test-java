package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientTaxLotAdjustmentCodePrefixRule(String prefix) implements LenientTaxLotAdjustmentRule {
    @Override
    public List<String> check(LenientTaxLotAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
