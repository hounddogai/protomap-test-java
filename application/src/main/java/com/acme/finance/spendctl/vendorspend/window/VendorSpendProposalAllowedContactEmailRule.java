package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VendorSpendProposalAllowedContactEmailRule(List<String> allowed) implements VendorSpendProposalRule {
    @Override
    public List<String> check(VendorSpendProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is duplicated", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
