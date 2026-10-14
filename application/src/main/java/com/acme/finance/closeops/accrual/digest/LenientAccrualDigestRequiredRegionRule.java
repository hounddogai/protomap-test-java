package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.List;

public record LenientAccrualDigestRequiredRegionRule(String message) implements LenientAccrualDigestRule {
    @Override
    public List<String> check(LenientAccrualDigest item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
