package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record BatchedPolicyBreachManifestRequiredNameRule(String message) implements BatchedPolicyBreachManifestRule {
    @Override
    public List<String> check(BatchedPolicyBreachManifest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
