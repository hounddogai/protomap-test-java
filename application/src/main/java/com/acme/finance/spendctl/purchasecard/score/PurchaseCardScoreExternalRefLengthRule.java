package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardScoreExternalRefLengthRule(int maxLength) implements PurchaseCardScoreRule {
    @Override
    public List<String> check(PurchaseCardScore item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
