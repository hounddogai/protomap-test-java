package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleAgreementAllowedCurrencyRule(
        List<String> allowed) implements PaymentScheduleAgreementRule {
    @Override
    public List<String> check(PaymentScheduleAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is expired", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
