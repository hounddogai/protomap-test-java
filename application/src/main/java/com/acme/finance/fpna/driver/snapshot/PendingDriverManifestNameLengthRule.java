package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverManifestNameLengthRule(int maxLength) implements PendingDriverManifestRule {
    @Override
    public List<String> check(PendingDriverManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
