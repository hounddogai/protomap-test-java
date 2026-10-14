package com.acme.finance.leasing.paymentschedule.draft;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleDraftVersionRangeRule(int min, int max) implements PaymentScheduleDraftRule {
    @Override
    public List<String> check(PaymentScheduleDraft item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
