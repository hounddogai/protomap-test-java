package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioProposalContactEmailLengthRule(int maxLength) implements DefaultScenarioProposalRule {
    @Override
    public List<String> check(DefaultScenarioProposal item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
