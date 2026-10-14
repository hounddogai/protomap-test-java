package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredRightOfUseBudgetAllowedTitleRule(List<String> allowed) implements TieredRightOfUseBudgetRule {
    @Override
    public List<String> check(TieredRightOfUseBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is stale", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
