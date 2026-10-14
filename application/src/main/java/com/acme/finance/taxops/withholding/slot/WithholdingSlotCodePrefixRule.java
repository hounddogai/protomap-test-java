package com.acme.finance.taxops.withholding.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingSlotCodePrefixRule(String prefix) implements WithholdingSlotRule {
    @Override
    public List<String> check(WithholdingSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
