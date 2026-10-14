package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record DefaultVendorSpendPlanRequiredCodeRule(String message) implements DefaultVendorSpendPlanRule {
    @Override
    public List<String> check(DefaultVendorSpendPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
