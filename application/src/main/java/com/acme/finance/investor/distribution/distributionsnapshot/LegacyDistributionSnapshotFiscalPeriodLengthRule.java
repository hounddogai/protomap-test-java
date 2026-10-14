package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyDistributionSnapshotFiscalPeriodLengthRule(
        int maxLength) implements LegacyDistributionSnapshotRule {
    @Override
    public List<String> check(LegacyDistributionSnapshot item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
