package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentSchedulePolicyAllowedCodeRule(List<String> allowed) implements PaymentSchedulePolicyRule {
    @Override
    public List<String> check(PaymentSchedulePolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
