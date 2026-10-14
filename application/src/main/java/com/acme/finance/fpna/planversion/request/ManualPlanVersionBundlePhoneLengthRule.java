package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionBundlePhoneLengthRule(int maxLength) implements ManualPlanVersionBundleRule {
    @Override
    public List<String> check(ManualPlanVersionBundle item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
