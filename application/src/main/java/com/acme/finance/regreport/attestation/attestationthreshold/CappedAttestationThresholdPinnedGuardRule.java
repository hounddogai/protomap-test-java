package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public record CappedAttestationThresholdPinnedGuardRule(int limit) implements CappedAttestationThresholdRule {
    @Override
    public List<String> check(CappedAttestationThreshold item) {
        if (item.isPinned() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while pinned", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
