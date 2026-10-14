package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptEstimateBookingDateRangeRule(int min, int max) implements ReceiptEstimateRule {
    @Override
    public List<String> check(ReceiptEstimate item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
