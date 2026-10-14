package com.acme.finance.taxops.taxlot.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxLotDigestCodePrefixRule(String prefix) implements TaxLotDigestRule {
    @Override
    public List<String> check(TaxLotDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
