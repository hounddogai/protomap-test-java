package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictAllocationManifestAllowedSummaryRule(List<String> allowed) implements StrictAllocationManifestRule {
    @Override
    public List<String> check(StrictAllocationManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is inconsistent", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
