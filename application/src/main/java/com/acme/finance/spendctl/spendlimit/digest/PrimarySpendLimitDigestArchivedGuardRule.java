package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record PrimarySpendLimitDigestArchivedGuardRule(double limit) implements PrimarySpendLimitDigestRule {
    @Override
    public List<String> check(PrimarySpendLimitDigest item) {
        if (item.isArchived() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while archived", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
