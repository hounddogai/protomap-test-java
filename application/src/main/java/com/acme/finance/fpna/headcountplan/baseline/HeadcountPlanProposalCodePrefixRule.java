package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record HeadcountPlanProposalCodePrefixRule(String prefix) implements HeadcountPlanProposalRule {
    @Override
    public List<String> check(HeadcountPlanProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
