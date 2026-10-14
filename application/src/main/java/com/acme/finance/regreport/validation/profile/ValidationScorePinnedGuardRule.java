package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public record ValidationScorePinnedGuardRule(double limit) implements ValidationScoreRule {
    @Override
    public List<String> check(ValidationScore item) {
        if (item.isPinned() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while pinned", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
