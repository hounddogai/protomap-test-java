package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackPaymentScheduleManifestInterestRateRangeRule(
        double min,
        double max) implements FallbackPaymentScheduleManifestRule {
    @Override
    public List<String> check(FallbackPaymentScheduleManifest item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
