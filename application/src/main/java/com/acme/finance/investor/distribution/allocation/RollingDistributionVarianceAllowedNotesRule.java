package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingDistributionVarianceAllowedNotesRule(
        List<String> allowed) implements RollingDistributionVarianceRule {
    @Override
    public List<String> check(RollingDistributionVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is duplicated", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
