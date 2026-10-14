package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallBatchAllowedTitleRule(List<String> allowed) implements CapitalCallBatchRule {
    @Override
    public List<String> check(CapitalCallBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is duplicated", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
