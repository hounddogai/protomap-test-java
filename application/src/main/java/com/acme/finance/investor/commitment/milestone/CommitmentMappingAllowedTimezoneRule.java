package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CommitmentMappingAllowedTimezoneRule(List<String> allowed) implements CommitmentMappingRule {
    @Override
    public List<String> check(CommitmentMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is above maximum", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
