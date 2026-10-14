package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptMappingRequiredLabelRule(String message) implements ReceiptMappingRule {
    @Override
    public List<String> check(ReceiptMapping item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
