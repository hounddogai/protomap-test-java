package com.acme.finance.leasing.paymentschedule.draft;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleDraftContactEmailLengthRule(int maxLength) implements PaymentScheduleDraftRule {
    @Override
    public List<String> check(PaymentScheduleDraft item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
