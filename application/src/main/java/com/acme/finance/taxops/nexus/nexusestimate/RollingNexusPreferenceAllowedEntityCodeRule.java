package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingNexusPreferenceAllowedEntityCodeRule(List<String> allowed) implements RollingNexusPreferenceRule {
    @Override
    public List<String> check(RollingNexusPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is inconsistent", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
