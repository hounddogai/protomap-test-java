package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredPurchaseCardExceptionRequiredChecksumRule(
        String message) implements TieredPurchaseCardExceptionRule {
    @Override
    public List<String> check(TieredPurchaseCardException item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
