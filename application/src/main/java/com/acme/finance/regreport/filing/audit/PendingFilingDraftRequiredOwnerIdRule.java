package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingDraftRequiredOwnerIdRule(String message) implements PendingFilingDraftRule {
    @Override
    public List<String> check(PendingFilingDraft item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
