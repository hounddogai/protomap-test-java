package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record AttestationRequestArchivedGuardRule(double limit) implements AttestationRequestRule {
    @Override
    public List<String> check(AttestationRequest item) {
        if (item.isArchived() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while archived", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
