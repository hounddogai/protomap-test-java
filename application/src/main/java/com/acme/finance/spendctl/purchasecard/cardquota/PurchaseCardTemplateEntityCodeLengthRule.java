package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTemplateEntityCodeLengthRule(int maxLength) implements PurchaseCardTemplateRule {
    @Override
    public List<String> check(PurchaseCardTemplate item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
