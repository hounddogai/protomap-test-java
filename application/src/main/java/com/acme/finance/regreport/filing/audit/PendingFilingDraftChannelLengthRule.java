package com.acme.finance.regreport.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record PendingFilingDraftChannelLengthRule(int maxLength) implements PendingFilingDraftRule {
    @Override
    public List<String> check(PendingFilingDraft item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
