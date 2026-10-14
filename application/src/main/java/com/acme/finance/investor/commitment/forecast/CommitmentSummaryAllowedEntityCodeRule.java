package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CommitmentSummaryAllowedEntityCodeRule(List<String> allowed) implements CommitmentSummaryRule {
    @Override
    public List<String> check(CommitmentSummary item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is missing", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
