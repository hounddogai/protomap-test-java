package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingNexusMappingAllowedEntityCodeRule(List<String> allowed) implements RollingNexusMappingRule {
    @Override
    public List<String> check(RollingNexusMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is stale", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
