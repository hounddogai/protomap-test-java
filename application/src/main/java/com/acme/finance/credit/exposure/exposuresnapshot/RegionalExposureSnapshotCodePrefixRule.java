package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalExposureSnapshotCodePrefixRule(String prefix) implements RegionalExposureSnapshotRule {
    @Override
    public List<String> check(RegionalExposureSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
