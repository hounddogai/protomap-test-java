package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveFilingManifestAllowedCounterpartyRule(
        List<String> allowed) implements AdaptiveFilingManifestRule {
    @Override
    public List<String> check(AdaptiveFilingManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is not allowed", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
