package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public record BatchedVendorSpendScheduleRequiredCodeRule(String message) implements BatchedVendorSpendScheduleRule {
    @Override
    public List<String> check(BatchedVendorSpendSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
