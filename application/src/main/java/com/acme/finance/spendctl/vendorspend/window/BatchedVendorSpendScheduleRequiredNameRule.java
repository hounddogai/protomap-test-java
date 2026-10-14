package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedVendorSpendScheduleRequiredNameRule(String message) implements BatchedVendorSpendScheduleRule {
    @Override
    public List<String> check(BatchedVendorSpendSchedule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
