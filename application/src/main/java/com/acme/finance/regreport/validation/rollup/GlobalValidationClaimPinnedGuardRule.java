package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalValidationClaimPinnedGuardRule(int limit) implements GlobalValidationClaimRule {
    @Override
    public List<String> check(GlobalValidationClaim item) {
        if (item.isPinned() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while pinned", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
