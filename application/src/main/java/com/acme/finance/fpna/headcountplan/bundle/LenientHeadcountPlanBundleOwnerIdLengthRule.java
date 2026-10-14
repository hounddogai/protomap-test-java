package com.acme.finance.fpna.headcountplan.bundle;

import java.util.ArrayList;
import java.util.List;

public record LenientHeadcountPlanBundleOwnerIdLengthRule(int maxLength) implements LenientHeadcountPlanBundleRule {
    @Override
    public List<String> check(LenientHeadcountPlanBundle item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
