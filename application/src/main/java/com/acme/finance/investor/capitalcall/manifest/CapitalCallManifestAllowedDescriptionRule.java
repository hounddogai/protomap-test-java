package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallManifestAllowedDescriptionRule(List<String> allowed) implements CapitalCallManifestRule {
    @Override
    public List<String> check(CapitalCallManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is inconsistent", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
