package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedExposureBudgetAllowedTitleRule(List<String> allowed) implements CappedExposureBudgetRule {
    @Override
    public List<String> check(CappedExposureBudget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is out of range", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
