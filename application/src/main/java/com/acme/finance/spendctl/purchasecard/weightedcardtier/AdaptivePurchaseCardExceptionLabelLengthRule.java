package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardExceptionLabelLengthRule(int maxLength) implements AdaptivePurchaseCardExceptionRule {
    @Override
    public List<String> check(AdaptivePurchaseCardException item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
