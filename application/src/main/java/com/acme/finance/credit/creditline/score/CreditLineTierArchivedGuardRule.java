package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public record CreditLineTierArchivedGuardRule(double limit) implements CreditLineTierRule {
    @Override
    public List<String> check(CreditLineTier item) {
        if (item.isArchived() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while archived", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
