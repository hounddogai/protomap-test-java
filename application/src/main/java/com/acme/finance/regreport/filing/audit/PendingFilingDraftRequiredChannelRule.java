package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingDraftRequiredChannelRule(String message) implements PendingFilingDraftRule {
    @Override
    public List<String> check(PendingFilingDraft item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
