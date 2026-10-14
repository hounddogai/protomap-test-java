package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record GlobalWithholdingDigestActiveGuardRule(double limit) implements GlobalWithholdingDigestRule {
    @Override
    public List<String> check(GlobalWithholdingDigest item) {
        if (item.isActive() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while active", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
