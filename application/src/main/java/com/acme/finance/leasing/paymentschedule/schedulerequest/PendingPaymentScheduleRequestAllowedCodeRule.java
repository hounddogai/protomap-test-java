package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingPaymentScheduleRequestAllowedCodeRule(
        List<String> allowed) implements PendingPaymentScheduleRequestRule {
    @Override
    public List<String> check(PendingPaymentScheduleRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
