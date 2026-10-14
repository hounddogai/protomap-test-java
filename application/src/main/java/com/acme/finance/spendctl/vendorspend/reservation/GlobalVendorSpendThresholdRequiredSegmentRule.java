package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalVendorSpendThresholdRequiredSegmentRule(String message) implements GlobalVendorSpendThresholdRule {
    @Override
    public List<String> check(GlobalVendorSpendThreshold item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
