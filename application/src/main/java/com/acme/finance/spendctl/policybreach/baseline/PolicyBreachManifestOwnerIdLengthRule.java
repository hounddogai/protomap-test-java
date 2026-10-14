package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachManifestOwnerIdLengthRule(int maxLength) implements PolicyBreachManifestRule {
    @Override
    public List<String> check(PolicyBreachManifest item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
