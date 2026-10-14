package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualStandalonePriceMilestoneAllowedTitleRule(
        List<String> allowed) implements ManualStandalonePriceMilestoneRule {
    @Override
    public List<String> check(ManualStandalonePriceMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
