package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingDeferralDraftAllowedContactEmailRule(List<String> allowed) implements PendingDeferralDraftRule {
    @Override
    public List<String> check(PendingDeferralDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is too long", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
