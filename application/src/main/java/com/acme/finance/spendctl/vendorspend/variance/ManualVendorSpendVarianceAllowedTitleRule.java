package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualVendorSpendVarianceAllowedTitleRule(List<String> allowed) implements ManualVendorSpendVarianceRule {
    @Override
    public List<String> check(ManualVendorSpendVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is duplicated", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
