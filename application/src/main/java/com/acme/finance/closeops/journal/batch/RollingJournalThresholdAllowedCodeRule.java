package com.acme.finance.closeops.journal.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingJournalThresholdAllowedCodeRule(List<String> allowed) implements RollingJournalThresholdRule {
    @Override
    public List<String> check(RollingJournalThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
