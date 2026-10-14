package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingAttestationMilestonePinnedGuardRule(int limit) implements PendingAttestationMilestoneRule {
    @Override
    public List<String> check(PendingAttestationMilestone item) {
        if (item.isPinned() && item.getValueDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("value date %s exceeds %s while pinned", item.getValueDate(), limit)));
        }
        return new ArrayList<>();
    }
}
