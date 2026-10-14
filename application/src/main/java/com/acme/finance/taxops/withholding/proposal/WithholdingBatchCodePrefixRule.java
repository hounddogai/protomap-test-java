package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingBatchCodePrefixRule(String prefix) implements WithholdingBatchRule {
    @Override
    public List<String> check(WithholdingBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
