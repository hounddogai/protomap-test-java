package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public record BillingManifestCostCenterLengthRule(int maxLength) implements BillingManifestRule {
    @Override
    public List<String> check(BillingManifest item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
