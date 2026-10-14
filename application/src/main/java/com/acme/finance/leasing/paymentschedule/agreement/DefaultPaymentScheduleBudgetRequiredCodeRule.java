package com.acme.finance.leasing.paymentschedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record DefaultPaymentScheduleBudgetRequiredCodeRule(String message) implements DefaultPaymentScheduleBudgetRule {
    @Override
    public List<String> check(DefaultPaymentScheduleBudget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
