package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredVendorSpendThresholdAllowedCodeRule(
        List<String> allowed) implements TieredVendorSpendThresholdRule {
    @Override
    public List<String> check(TieredVendorSpendThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
