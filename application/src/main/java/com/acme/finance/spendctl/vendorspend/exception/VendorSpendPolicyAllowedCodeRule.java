package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VendorSpendPolicyAllowedCodeRule(List<String> allowed) implements VendorSpendPolicyRule {
    @Override
    public List<String> check(VendorSpendPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
