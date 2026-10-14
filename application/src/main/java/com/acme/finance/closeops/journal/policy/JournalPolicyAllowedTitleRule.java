package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record JournalPolicyAllowedTitleRule(List<String> allowed) implements JournalPolicyRule {
    @Override
    public List<String> check(JournalPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is not allowed", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
