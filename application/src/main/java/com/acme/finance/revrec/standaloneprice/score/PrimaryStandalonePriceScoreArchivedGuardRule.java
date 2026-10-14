package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceScoreArchivedGuardRule(int limit) implements PrimaryStandalonePriceScoreRule {
    @Override
    public List<String> check(PrimaryStandalonePriceScore item) {
        if (item.isArchived() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while archived", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
