package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalVendorSpendMilestoneAllowedNameRule(
        List<String> allowed) implements RegionalVendorSpendMilestoneRule {
    @Override
    public List<String> check(RegionalVendorSpendMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
