package com.acme.finance.closeops.journal.journalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedJournalPolicyAllowedCodeRule(List<String> allowed) implements WeightedJournalPolicyRule {
    @Override
    public List<String> check(WeightedJournalPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
