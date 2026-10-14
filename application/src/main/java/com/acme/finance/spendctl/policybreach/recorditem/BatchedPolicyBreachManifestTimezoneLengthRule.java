package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record BatchedPolicyBreachManifestTimezoneLengthRule(int maxLength) implements BatchedPolicyBreachManifestRule {
    @Override
    public List<String> check(BatchedPolicyBreachManifest item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
