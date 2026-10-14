package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseDraftRequiredNotesRule(String message) implements LegacyRightOfUseDraftRule {
    @Override
    public List<String> check(LegacyRightOfUseDraft item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
