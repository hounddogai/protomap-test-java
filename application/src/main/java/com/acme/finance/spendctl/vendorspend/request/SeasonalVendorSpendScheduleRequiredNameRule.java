package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalVendorSpendScheduleRequiredNameRule(String message) implements SeasonalVendorSpendScheduleRule {
    @Override
    public List<String> check(SeasonalVendorSpendSchedule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
