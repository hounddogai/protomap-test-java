package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverManifestRequiredSourceRule(String message) implements PendingDriverManifestRule {
    @Override
    public List<String> check(PendingDriverManifest item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
