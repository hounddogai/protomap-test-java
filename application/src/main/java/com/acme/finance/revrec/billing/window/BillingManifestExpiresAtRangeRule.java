package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public record BillingManifestExpiresAtRangeRule(int min, int max) implements BillingManifestRule {
    @Override
    public List<String> check(BillingManifest item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
