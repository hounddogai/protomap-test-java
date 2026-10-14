package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PeriodCloseExceptionAllowedCategoryRule(List<String> allowed) implements PeriodCloseExceptionRule {
    @Override
    public List<String> check(PeriodCloseException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is unknown", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
