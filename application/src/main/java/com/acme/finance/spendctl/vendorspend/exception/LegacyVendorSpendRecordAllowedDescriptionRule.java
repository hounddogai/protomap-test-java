package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyVendorSpendRecordAllowedDescriptionRule(
        List<String> allowed) implements LegacyVendorSpendRecordRule {
    @Override
    public List<String> check(LegacyVendorSpendRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is missing", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
