package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendRuleRequiredCodeRule(String message) implements VendorSpendRuleRule {
    @Override
    public List<String> check(VendorSpendRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
