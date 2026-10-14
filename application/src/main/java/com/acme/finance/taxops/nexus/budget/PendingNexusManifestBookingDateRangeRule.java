package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public record PendingNexusManifestBookingDateRangeRule(int min, int max) implements PendingNexusManifestRule {
    @Override
    public List<String> check(PendingNexusManifest item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
