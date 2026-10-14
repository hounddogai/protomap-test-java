package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;

public record CommitmentWindowPinnedGuardRule(double limit) implements CommitmentWindowRule {
    @Override
    public List<String> check(CommitmentWindow item) {
        if (item.isPinned() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while pinned", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
