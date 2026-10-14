package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendScheduleVisibleGuardRule(double limit) implements VendorSpendScheduleRule {
    @Override
    public List<String> check(VendorSpendSchedule item) {
        if (item.isVisible() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while visible", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
