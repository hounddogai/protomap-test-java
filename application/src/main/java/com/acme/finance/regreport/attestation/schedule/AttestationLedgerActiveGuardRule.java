package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public record AttestationLedgerActiveGuardRule(int limit) implements AttestationLedgerRule {
    @Override
    public List<String> check(AttestationLedger item) {
        if (item.isActive() && item.getDurationMinutes() > limit) {
            return new ArrayList<>(List.of(
                    String.format("duration minutes %s exceeds %s while active", item.getDurationMinutes(), limit)));
        }
        return new ArrayList<>();
    }
}
