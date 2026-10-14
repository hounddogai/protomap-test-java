package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnSnapshotRequiredLocaleRule(
        String message) implements LegacyStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(LegacyStatutoryReturnSnapshot item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
