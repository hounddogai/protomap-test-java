package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachManifestLabelLengthRule(int maxLength) implements PolicyBreachManifestRule {
    @Override
    public List<String> check(PolicyBreachManifest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
