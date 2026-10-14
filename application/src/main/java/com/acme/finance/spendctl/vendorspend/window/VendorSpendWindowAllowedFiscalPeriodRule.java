package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VendorSpendWindowAllowedFiscalPeriodRule(List<String> allowed) implements VendorSpendWindowRule {
    @Override
    public List<String> check(VendorSpendWindow item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is blocked", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
