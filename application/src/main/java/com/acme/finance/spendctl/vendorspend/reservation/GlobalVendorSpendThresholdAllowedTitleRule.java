package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalVendorSpendThresholdAllowedTitleRule(
        List<String> allowed) implements GlobalVendorSpendThresholdRule {
    @Override
    public List<String> check(GlobalVendorSpendThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is below minimum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
