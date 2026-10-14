package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalTaxReturnPolicyApprovedGuardRule(double limit) implements GlobalTaxReturnPolicyRule {
    @Override
    public List<String> check(GlobalTaxReturnPolicy item) {
        if (item.isApproved() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while approved", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
