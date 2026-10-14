package com.acme.finance.leasing.rightofuse.usetier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RightOfUseBudgetAllowedTitleRule(List<String> allowed) implements RightOfUseBudgetRule {
    @Override
    public List<String> check(RightOfUseBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is below minimum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
