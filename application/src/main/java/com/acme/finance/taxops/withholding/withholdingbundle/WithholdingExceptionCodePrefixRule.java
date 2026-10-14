package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingExceptionCodePrefixRule(String prefix) implements WithholdingExceptionRule {
    @Override
    public List<String> check(WithholdingException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
