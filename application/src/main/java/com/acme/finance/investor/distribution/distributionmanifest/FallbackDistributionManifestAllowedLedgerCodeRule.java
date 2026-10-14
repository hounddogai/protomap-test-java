package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackDistributionManifestAllowedLedgerCodeRule(
        List<String> allowed) implements FallbackDistributionManifestRule {
    @Override
    public List<String> check(FallbackDistributionManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is expired", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
