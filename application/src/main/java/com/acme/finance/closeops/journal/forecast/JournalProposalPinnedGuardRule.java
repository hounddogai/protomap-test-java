package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record JournalProposalPinnedGuardRule(int limit) implements JournalProposalRule {
    @Override
    public List<String> check(JournalProposal item) {
        if (item.isPinned() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while pinned", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
