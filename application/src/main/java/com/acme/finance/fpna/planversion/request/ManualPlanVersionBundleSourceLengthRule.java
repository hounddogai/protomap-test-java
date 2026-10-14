package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public record ManualPlanVersionBundleSourceLengthRule(int maxLength) implements ManualPlanVersionBundleRule {
    @Override
    public List<String> check(ManualPlanVersionBundle item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
