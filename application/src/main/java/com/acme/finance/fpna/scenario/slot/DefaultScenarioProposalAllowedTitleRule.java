package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultScenarioProposalAllowedTitleRule(List<String> allowed) implements DefaultScenarioProposalRule {
    @Override
    public List<String> check(DefaultScenarioProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is unknown", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
