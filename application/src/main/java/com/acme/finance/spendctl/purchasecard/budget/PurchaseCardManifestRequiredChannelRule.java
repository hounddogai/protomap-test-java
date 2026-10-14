package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardManifestRequiredChannelRule(String message) implements PurchaseCardManifestRule {
    @Override
    public List<String> check(PurchaseCardManifest item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
