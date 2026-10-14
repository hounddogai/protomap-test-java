package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalFundSlotCodePrefixRule(String prefix) implements GlobalFundSlotRule {
    @Override
    public List<String> check(GlobalFundSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
