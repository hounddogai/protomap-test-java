package com.acme.finance.fpna.scenario.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalScenarioProposalCodePrefixRule(String prefix) implements RegionalScenarioProposalRule {
    @Override
    public List<String> check(RegionalScenarioProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
