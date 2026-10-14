package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record DriverManifestRevisionRangeRule(int min, int max) implements DriverManifestRule {
    @Override
    public List<String> check(DriverManifest item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
