package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record FallbackCreditLineProfileApprovedGuardRule(int limit) implements FallbackCreditLineProfileRule {
    @Override
    public List<String> check(FallbackCreditLineProfile item) {
        if (item.isApproved() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while approved", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
