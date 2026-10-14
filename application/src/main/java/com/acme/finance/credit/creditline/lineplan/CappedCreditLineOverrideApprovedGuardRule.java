package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record CappedCreditLineOverrideApprovedGuardRule(int limit) implements CappedCreditLineOverrideRule {
    @Override
    public List<String> check(CappedCreditLineOverride item) {
        if (item.isApproved() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while approved", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
