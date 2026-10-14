package com.acme.finance.spendctl.vendorspend.plan;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendPlanRequiredCodeRule(String message) implements VendorSpendPlanRule {
    @Override
    public List<String> check(VendorSpendPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
