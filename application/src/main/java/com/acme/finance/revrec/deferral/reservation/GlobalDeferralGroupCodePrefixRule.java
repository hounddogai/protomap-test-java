package com.acme.finance.revrec.deferral.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalDeferralGroupCodePrefixRule(String prefix) implements GlobalDeferralGroupRule {
    @Override
    public List<String> check(GlobalDeferralGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
