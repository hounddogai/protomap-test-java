package com.acme.finance.spendctl.vendorspend.draft;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendDraftApprovedGuardRule(double limit) implements VendorSpendDraftRule {
    @Override
    public List<String> check(VendorSpendDraft item) {
        if (item.isApproved() && item.getWeight() > limit) {
            return new ArrayList<>(List.of(
                    String.format("weight %s exceeds %s while approved", item.getWeight(), limit)));
        }
        return new ArrayList<>();
    }
}
