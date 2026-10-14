package com.acme.finance.taxops.withholding.bundle;

import java.util.ArrayList;
import java.util.List;

public record WithholdingManifestRequiredChecksumRule(String message) implements WithholdingManifestRule {
    @Override
    public List<String> check(WithholdingManifest item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
