package com.acme.finance.investor.distribution.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingDistributionManifestAllowedContactEmailRule(
        List<String> allowed) implements PendingDistributionManifestRule {
    @Override
    public List<String> check(PendingDistributionManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is too long", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
