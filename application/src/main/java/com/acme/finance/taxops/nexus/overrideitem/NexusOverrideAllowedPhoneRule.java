package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusOverrideAllowedPhoneRule(List<String> allowed) implements NexusOverrideRule {
    @Override
    public List<String> check(NexusOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is above maximum", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
