package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardProfileExternalRefLengthRule(int maxLength) implements PurchaseCardProfileRule {
    @Override
    public List<String> check(PurchaseCardProfile item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
