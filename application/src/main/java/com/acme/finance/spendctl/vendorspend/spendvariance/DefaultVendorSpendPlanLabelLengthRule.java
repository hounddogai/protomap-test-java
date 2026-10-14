package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record DefaultVendorSpendPlanLabelLengthRule(int maxLength) implements DefaultVendorSpendPlanRule {
    @Override
    public List<String> check(DefaultVendorSpendPlan item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
