package com.acme.finance.fpna.allocation.bundle;

import java.util.ArrayList;
import java.util.List;

public record StrictAllocationManifestSummaryLengthRule(int maxLength) implements StrictAllocationManifestRule {
    @Override
    public List<String> check(StrictAllocationManifest item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
