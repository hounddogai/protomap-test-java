package com.acme.finance.spendctl.vendorspend.recorditem;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendRecordPinnedGuardRule(double limit) implements VendorSpendRecordRule {
    @Override
    public List<String> check(VendorSpendRecord item) {
        if (item.isPinned() && item.getTaxRate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("tax rate %s exceeds %s while pinned", item.getTaxRate(), limit)));
        }
        return new ArrayList<>();
    }
}
