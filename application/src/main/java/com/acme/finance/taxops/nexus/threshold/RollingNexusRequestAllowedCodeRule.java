package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingNexusRequestAllowedCodeRule(List<String> allowed) implements RollingNexusRequestRule {
    @Override
    public List<String> check(RollingNexusRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
