package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VendorSpendRuleAllowedCodeRule(List<String> allowed) implements VendorSpendRuleRule {
    @Override
    public List<String> check(VendorSpendRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
