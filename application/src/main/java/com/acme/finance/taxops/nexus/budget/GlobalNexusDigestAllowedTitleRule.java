package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalNexusDigestAllowedTitleRule(List<String> allowed) implements GlobalNexusDigestRule {
    @Override
    public List<String> check(GlobalNexusDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is below minimum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
