package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DeferralDraftAllowedSummaryRule(List<String> allowed) implements DeferralDraftRule {
    @Override
    public List<String> check(DeferralDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is above maximum", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
