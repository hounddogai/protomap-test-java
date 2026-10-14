package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record FallbackVendorSpendSegmentCodeLengthRule(int maxLength) implements FallbackVendorSpendSegmentRule {
    @Override
    public List<String> check(FallbackVendorSpendSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
