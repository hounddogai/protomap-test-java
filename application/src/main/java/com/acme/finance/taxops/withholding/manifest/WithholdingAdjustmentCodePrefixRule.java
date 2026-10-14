package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingAdjustmentCodePrefixRule(String prefix) implements WithholdingAdjustmentRule {
    @Override
    public List<String> check(WithholdingAdjustment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
