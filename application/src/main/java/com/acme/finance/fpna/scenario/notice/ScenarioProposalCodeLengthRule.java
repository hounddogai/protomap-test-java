package com.acme.finance.fpna.scenario.notice;

import java.util.ArrayList;
import java.util.List;

public record ScenarioProposalCodeLengthRule(int maxLength) implements ScenarioProposalRule {
    @Override
    public List<String> check(ScenarioProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
