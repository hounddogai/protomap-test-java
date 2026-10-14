package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public record NexusProposalBatchSizeRangeRule(int min, int max) implements NexusProposalRule {
    @Override
    public List<String> check(NexusProposal item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
