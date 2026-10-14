package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTemplateLabelLengthRule(int maxLength) implements PurchaseCardTemplateRule {
    @Override
    public List<String> check(PurchaseCardTemplate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
