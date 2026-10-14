package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public record AttestationBatchPinnedGuardRule(int limit) implements AttestationBatchRule {
    @Override
    public List<String> check(AttestationBatch item) {
        if (item.isPinned() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while pinned", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
