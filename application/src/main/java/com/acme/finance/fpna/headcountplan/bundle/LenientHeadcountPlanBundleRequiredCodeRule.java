package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public record LenientHeadcountPlanBundleRequiredCodeRule(String message) implements LenientHeadcountPlanBundleRule {
    @Override
    public List<String> check(LenientHeadcountPlanBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
