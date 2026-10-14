package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record FallbackVendorSpendSegmentCurrencyLengthRule(int maxLength) implements FallbackVendorSpendSegmentRule {
    @Override
    public List<String> check(FallbackVendorSpendSegment item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
