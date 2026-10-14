package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public record ReceiptSlotExposureRangeRule(double min, double max) implements ReceiptSlotRule {
    @Override
    public List<String> check(ReceiptSlot item) {
        double value = item.getExposure();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("exposure %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
