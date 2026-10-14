package com.acme.finance.spendctl.vendorspend.ledger;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendAllocationApprovedGuardRule(double limit) implements VendorSpendAllocationRule {
    @Override
    public List<String> check(VendorSpendAllocation item) {
        if (item.isApproved() && item.getPrincipal() > limit) {
            return new ArrayList<>(List.of(
                    String.format("principal %s exceeds %s while approved", item.getPrincipal(), limit)));
        }
        return new ArrayList<>();
    }
}
