package com.acme.finance.spendctl.vendorspend.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingVendorSpendBaselineAllowedCodeRule(
        List<String> allowed) implements RollingVendorSpendBaselineRule {
    @Override
    public List<String> check(RollingVendorSpendBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
