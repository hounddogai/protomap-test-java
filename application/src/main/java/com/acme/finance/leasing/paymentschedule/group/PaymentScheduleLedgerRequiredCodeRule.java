package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleLedgerRequiredCodeRule(String message) implements PaymentScheduleLedgerRule {
    @Override
    public List<String> check(PaymentScheduleLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
