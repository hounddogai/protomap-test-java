package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineManifestApprovedGuardRule(int limit) implements WeightedCreditLineManifestRule {
    @Override
    public List<String> check(WeightedCreditLineManifest item) {
        if (item.isApproved() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while approved", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
