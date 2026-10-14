package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingDraftCodePrefixRule(String prefix) implements WithholdingDraftRule {
    @Override
    public List<String> check(WithholdingDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
