package com.acme.finance.closeops.journal.journalforecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record JournalEstimateAllowedCodeRule(List<String> allowed) implements JournalEstimateRule {
    @Override
    public List<String> check(JournalEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
