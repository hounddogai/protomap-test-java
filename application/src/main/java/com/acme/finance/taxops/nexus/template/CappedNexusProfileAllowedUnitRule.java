package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedNexusProfileAllowedUnitRule(List<String> allowed) implements CappedNexusProfileRule {
    @Override
    public List<String> check(CappedNexusProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is missing", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
