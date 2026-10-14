package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceWindowTagsLimitRule(
        int maxCount,
        List<String> banned) implements AdaptiveStandalonePriceWindowRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceWindow item) {
        List<String> problems = new ArrayList<>();
        if (item.getTags().size() > maxCount) {
            problems.add(String.format("has %s tags, at most %s allowed", item.getTags().size(), maxCount));
        }
        for (String tag : item.getTags()) {
            if (banned.contains(tag)) {
                problems.add(String.format("tag %s is not allowed", tag));
            }
        }
        return problems;
    }
}
