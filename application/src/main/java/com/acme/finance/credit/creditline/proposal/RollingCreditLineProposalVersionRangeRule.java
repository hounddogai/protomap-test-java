package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;

public record RollingCreditLineProposalVersionRangeRule(int min, int max) implements RollingCreditLineProposalRule {
    @Override
    public List<String> check(RollingCreditLineProposal item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
