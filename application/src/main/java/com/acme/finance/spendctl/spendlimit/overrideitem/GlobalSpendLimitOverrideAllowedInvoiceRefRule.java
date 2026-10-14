package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitOverrideAllowedInvoiceRefRule(
        List<String> allowed) implements GlobalSpendLimitOverrideRule {
    @Override
    public List<String> check(GlobalSpendLimitOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getInvoiceRef()))) {
            return new ArrayList<>(List.of(String.format("invoice ref %s is unknown", item.getInvoiceRef())));
        }
        return new ArrayList<>();
    }
}
