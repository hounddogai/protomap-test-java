package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public record RenewalClaimArchivedGuardRule(double limit) implements RenewalClaimRule {
    @Override
    public List<String> check(RenewalClaim item) {
        if (item.isArchived() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while archived", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
