package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendScheduleRequiredDescriptionRule(String message) implements VendorSpendScheduleRule {
    @Override
    public List<String> check(VendorSpendSchedule item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
