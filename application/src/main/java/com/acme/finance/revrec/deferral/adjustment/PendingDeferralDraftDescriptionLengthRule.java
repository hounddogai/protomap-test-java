package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PendingDeferralDraftDescriptionLengthRule(int maxLength) implements PendingDeferralDraftRule {
    @Override
    public List<String> check(PendingDeferralDraft item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
