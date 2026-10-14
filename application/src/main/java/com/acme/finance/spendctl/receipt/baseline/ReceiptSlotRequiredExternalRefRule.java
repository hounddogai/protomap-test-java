package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public record ReceiptSlotRequiredExternalRefRule(String message) implements ReceiptSlotRule {
    @Override
    public List<String> check(ReceiptSlot item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
