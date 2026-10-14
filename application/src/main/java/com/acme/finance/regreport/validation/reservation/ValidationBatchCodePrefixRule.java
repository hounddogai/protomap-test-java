package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationBatchCodePrefixRule(String prefix) implements ValidationBatchRule {
    @Override
    public List<String> check(ValidationBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
