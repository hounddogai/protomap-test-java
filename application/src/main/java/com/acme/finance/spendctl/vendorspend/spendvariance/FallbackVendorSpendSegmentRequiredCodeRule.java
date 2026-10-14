package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record FallbackVendorSpendSegmentRequiredCodeRule(String message) implements FallbackVendorSpendSegmentRule {
    @Override
    public List<String> check(FallbackVendorSpendSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
