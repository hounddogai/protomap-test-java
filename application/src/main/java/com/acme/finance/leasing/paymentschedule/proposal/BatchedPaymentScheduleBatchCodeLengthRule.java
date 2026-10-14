package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public record BatchedPaymentScheduleBatchCodeLengthRule(int maxLength) implements BatchedPaymentScheduleBatchRule {
    @Override
    public List<String> check(BatchedPaymentScheduleBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
