package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredVendorSpendMilestoneAllowedCurrencyRule(
        List<String> allowed) implements TieredVendorSpendMilestoneRule {
    @Override
    public List<String> check(TieredVendorSpendMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is blocked", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
