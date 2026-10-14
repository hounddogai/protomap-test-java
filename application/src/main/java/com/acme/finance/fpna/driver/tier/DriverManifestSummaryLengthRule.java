package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record DriverManifestSummaryLengthRule(int maxLength) implements DriverManifestRule {
    @Override
    public List<String> check(DriverManifest item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
