package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCreditLineManifestArchivedGuardRule(int limit) implements AdaptiveCreditLineManifestRule {
    @Override
    public List<String> check(AdaptiveCreditLineManifest item) {
        if (item.isArchived() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while archived", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
