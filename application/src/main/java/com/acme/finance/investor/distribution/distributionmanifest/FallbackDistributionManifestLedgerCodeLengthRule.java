package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackDistributionManifestLedgerCodeLengthRule(
        int maxLength) implements FallbackDistributionManifestRule {
    @Override
    public List<String> check(FallbackDistributionManifest item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
