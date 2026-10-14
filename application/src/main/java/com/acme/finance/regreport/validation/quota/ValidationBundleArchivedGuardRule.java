package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public record ValidationBundleArchivedGuardRule(int limit) implements ValidationBundleRule {
    @Override
    public List<String> check(ValidationBundle item) {
        if (item.isArchived() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("limit %s exceeds %s while archived", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
