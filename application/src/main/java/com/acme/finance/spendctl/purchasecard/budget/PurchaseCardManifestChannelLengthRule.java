package com.acme.finance.spendctl.purchasecard.budget;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardManifestChannelLengthRule(int maxLength) implements PurchaseCardManifestRule {
    @Override
    public List<String> check(PurchaseCardManifest item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
