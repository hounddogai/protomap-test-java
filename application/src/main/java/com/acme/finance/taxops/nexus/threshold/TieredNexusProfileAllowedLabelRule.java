package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredNexusProfileAllowedLabelRule(List<String> allowed) implements TieredNexusProfileRule {
    @Override
    public List<String> check(TieredNexusProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is expired", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
