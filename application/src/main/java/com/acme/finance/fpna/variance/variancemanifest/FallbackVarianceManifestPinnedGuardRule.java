package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackVarianceManifestPinnedGuardRule(int limit) implements FallbackVarianceManifestRule {
    @Override
    public List<String> check(FallbackVarianceManifest item) {
        if (item.isPinned() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while pinned", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
