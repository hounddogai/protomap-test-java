package com.acme.finance.spendctl.purchasecard.preference;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardEntryRequiredInvoiceRefRule(String message) implements PurchaseCardEntryRule {
    @Override
    public List<String> check(PurchaseCardEntry item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
