package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalNexusLedgerAllowedCodeRule(List<String> allowed) implements GlobalNexusLedgerRule {
    @Override
    public List<String> check(GlobalNexusLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
