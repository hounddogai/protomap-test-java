package com.acme.finance.spendctl.vendorspend.window;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendProposalRequiredCodeRule(String message) implements VendorSpendProposalRule {
    @Override
    public List<String> check(VendorSpendProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
