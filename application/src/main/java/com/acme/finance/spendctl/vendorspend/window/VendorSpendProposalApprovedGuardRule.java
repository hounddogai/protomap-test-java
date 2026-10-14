package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendProposalApprovedGuardRule(int limit) implements VendorSpendProposalRule {
    @Override
    public List<String> check(VendorSpendProposal item) {
        if (item.isApproved() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while approved", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
