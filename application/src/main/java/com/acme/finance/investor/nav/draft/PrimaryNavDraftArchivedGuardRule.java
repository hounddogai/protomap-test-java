package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public record PrimaryNavDraftArchivedGuardRule(int limit) implements PrimaryNavDraftRule {
    @Override
    public List<String> check(PrimaryNavDraft item) {
        if (item.isArchived() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("limit %s exceeds %s while archived", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
