package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveFilingManifestRequiredCounterpartyRule(String message) implements AdaptiveFilingManifestRule {
    @Override
    public List<String> check(AdaptiveFilingManifest item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
