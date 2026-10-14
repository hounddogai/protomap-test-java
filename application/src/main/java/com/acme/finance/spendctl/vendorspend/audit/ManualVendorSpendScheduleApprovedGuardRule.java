package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendScheduleApprovedGuardRule(double limit) implements ManualVendorSpendScheduleRule {
    @Override
    public List<String> check(ManualVendorSpendSchedule item) {
        if (item.isApproved() && item.getInterestRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("interest rate %s exceeds %s while approved", item.getInterestRate(), limit)));
        }
        return new ArrayList<>();
    }
}
