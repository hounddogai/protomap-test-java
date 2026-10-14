package com.acme.finance.leasing.paymentschedule.policy;

import java.util.ArrayList;
import java.util.List;

public record PaymentSchedulePolicyRequiredRegionRule(String message) implements PaymentSchedulePolicyRule {
    @Override
    public List<String> check(PaymentSchedulePolicy item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
