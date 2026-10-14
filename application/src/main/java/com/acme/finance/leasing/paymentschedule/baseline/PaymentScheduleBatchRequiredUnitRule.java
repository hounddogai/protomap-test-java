package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleBatchRequiredUnitRule(String message) implements PaymentScheduleBatchRule {
    @Override
    public List<String> check(PaymentScheduleBatch item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
