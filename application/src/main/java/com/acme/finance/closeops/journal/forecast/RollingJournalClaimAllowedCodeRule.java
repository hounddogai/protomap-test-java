package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingJournalClaimAllowedCodeRule(List<String> allowed) implements RollingJournalClaimRule {
    @Override
    public List<String> check(RollingJournalClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
