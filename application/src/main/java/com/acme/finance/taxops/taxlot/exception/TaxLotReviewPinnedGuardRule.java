package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public record TaxLotReviewPinnedGuardRule(int limit) implements TaxLotReviewRule {
    @Override
    public List<String> check(TaxLotReview item) {
        if (item.isPinned() && item.getSequence() > limit) {
            return new ArrayList<>(List.of(
                    String.format("sequence %s exceeds %s while pinned", item.getSequence(), limit)));
        }
        return new ArrayList<>();
    }
}
