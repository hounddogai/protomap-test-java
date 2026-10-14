package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationSnapshotCodePrefixRule(String prefix) implements ValidationSnapshotRule {
    @Override
    public List<String> check(ValidationSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
