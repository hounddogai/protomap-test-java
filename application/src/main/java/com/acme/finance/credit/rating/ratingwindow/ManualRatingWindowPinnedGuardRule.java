package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record ManualRatingWindowPinnedGuardRule(int limit) implements ManualRatingWindowRule {
    @Override
    public List<String> check(ManualRatingWindow item) {
        if (item.isPinned() && item.getSequence() > limit) {
            return new ArrayList<>(List.of(
                    String.format("sequence %s exceeds %s while pinned", item.getSequence(), limit)));
        }
        return new ArrayList<>();
    }
}
