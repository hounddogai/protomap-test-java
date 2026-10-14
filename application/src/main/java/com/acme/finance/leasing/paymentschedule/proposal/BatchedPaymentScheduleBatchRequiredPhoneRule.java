package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleBatchRequiredPhoneRule(String message) implements BatchedPaymentScheduleBatchRule {
    @Override
    public List<String> check(BatchedPaymentScheduleBatch item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
