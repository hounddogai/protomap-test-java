package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAgreementRequiredLabelRule(String message) implements PurchaseCardAgreementRule {
    @Override
    public List<String> check(PurchaseCardAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
