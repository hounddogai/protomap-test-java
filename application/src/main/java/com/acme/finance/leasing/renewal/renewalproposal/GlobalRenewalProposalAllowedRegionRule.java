package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalRenewalProposalAllowedRegionRule(List<String> allowed) implements GlobalRenewalProposalRule {
    @Override
    public List<String> check(GlobalRenewalProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is stale", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
