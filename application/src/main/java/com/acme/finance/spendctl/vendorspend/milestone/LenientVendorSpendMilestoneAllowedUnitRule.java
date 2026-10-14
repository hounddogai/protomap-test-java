package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientVendorSpendMilestoneAllowedUnitRule(
        List<String> allowed) implements LenientVendorSpendMilestoneRule {
    @Override
    public List<String> check(LenientVendorSpendMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is above maximum", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
