package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureSnapshotCodePrefixRule(String prefix) implements ExposureSnapshotRule {
    @Override
    public List<String> check(ExposureSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
