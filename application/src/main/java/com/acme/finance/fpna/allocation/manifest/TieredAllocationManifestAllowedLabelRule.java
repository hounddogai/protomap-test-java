package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredAllocationManifestAllowedLabelRule(List<String> allowed) implements TieredAllocationManifestRule {
    @Override
    public List<String> check(TieredAllocationManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
