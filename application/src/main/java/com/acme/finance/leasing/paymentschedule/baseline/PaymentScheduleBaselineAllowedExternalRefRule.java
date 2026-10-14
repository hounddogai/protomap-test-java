package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleBaselineAllowedExternalRefRule(
        List<String> allowed) implements PaymentScheduleBaselineRule {
    @Override
    public List<String> check(PaymentScheduleBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is stale", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
