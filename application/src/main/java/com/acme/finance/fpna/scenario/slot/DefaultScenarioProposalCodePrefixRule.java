package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DefaultScenarioProposalCodePrefixRule(String prefix) implements DefaultScenarioProposalRule {
    @Override
    public List<String> check(DefaultScenarioProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
