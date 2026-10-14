package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleClaimAllowedCodeRule(List<String> allowed) implements PaymentScheduleClaimRule {
    @Override
    public List<String> check(PaymentScheduleClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
