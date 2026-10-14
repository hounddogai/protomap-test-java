package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record JournalClaimAllowedLabelRule(List<String> allowed) implements JournalClaimRule {
    @Override
    public List<String> check(JournalClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
