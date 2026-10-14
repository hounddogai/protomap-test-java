package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictJournalClaimAllowedGlAccountRule(List<String> allowed) implements StrictJournalClaimRule {
    @Override
    public List<String> check(StrictJournalClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is above maximum", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
