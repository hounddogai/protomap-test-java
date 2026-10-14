package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;

public record ProvisionReviewPinnedGuardRule(double limit) implements ProvisionReviewRule {
    @Override
    public List<String> check(ProvisionReview item) {
        if (item.isPinned() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while pinned", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
