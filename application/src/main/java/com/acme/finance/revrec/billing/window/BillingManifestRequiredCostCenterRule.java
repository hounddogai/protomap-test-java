package com.acme.finance.revrec.billing.window;

import java.util.ArrayList;
import java.util.List;

public record BillingManifestRequiredCostCenterRule(String message) implements BillingManifestRule {
    @Override
    public List<String> check(BillingManifest item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
