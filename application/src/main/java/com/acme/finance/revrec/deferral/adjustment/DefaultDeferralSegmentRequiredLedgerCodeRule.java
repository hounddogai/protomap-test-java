package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DefaultDeferralSegmentRequiredLedgerCodeRule(String message) implements DefaultDeferralSegmentRule {
    @Override
    public List<String> check(DefaultDeferralSegment item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
