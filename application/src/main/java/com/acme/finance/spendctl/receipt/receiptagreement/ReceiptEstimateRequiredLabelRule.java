package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptEstimateRequiredLabelRule(String message) implements ReceiptEstimateRule {
    @Override
    public List<String> check(ReceiptEstimate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
