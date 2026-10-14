package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAgreementInvoiceRefLengthRule(int maxLength) implements PurchaseCardAgreementRule {
    @Override
    public List<String> check(PurchaseCardAgreement item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
