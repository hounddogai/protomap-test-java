package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientJournalThresholdAllowedCodeRule(List<String> allowed) implements LenientJournalThresholdRule {
    @Override
    public List<String> check(LenientJournalThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
