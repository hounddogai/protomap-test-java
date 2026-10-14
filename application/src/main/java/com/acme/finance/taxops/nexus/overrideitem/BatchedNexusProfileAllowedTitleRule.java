package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedNexusProfileAllowedTitleRule(List<String> allowed) implements BatchedNexusProfileRule {
    @Override
    public List<String> check(BatchedNexusProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is blocked", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
