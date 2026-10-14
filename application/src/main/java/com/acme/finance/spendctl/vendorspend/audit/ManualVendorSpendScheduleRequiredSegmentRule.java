package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendScheduleRequiredSegmentRule(String message) implements ManualVendorSpendScheduleRule {
    @Override
    public List<String> check(ManualVendorSpendSchedule item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
