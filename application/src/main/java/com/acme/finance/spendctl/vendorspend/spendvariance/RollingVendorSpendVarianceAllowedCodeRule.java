package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingVendorSpendVarianceAllowedCodeRule(
        List<String> allowed) implements RollingVendorSpendVarianceRule {
    @Override
    public List<String> check(RollingVendorSpendVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
