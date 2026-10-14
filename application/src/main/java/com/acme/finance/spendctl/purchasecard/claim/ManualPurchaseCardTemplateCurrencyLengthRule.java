package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualPurchaseCardTemplateCurrencyLengthRule(int maxLength) implements ManualPurchaseCardTemplateRule {
    @Override
    public List<String> check(ManualPurchaseCardTemplate item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
