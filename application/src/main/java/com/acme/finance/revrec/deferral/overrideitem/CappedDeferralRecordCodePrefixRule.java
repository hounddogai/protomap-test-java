package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedDeferralRecordCodePrefixRule(String prefix) implements CappedDeferralRecordRule {
    @Override
    public List<String> check(CappedDeferralRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
