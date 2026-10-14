package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record DefaultVendorSpendPlanTitleLengthRule(int maxLength) implements DefaultVendorSpendPlanRule {
    @Override
    public List<String> check(DefaultVendorSpendPlan item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
