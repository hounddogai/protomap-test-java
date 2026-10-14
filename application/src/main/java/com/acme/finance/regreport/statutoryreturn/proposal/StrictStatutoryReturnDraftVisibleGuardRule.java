package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnDraftVisibleGuardRule(double limit) implements StrictStatutoryReturnDraftRule {
    @Override
    public List<String> check(StrictStatutoryReturnDraft item) {
        if (item.isVisible() && item.getApprovalLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("approval limit %s exceeds %s while visible", item.getApprovalLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
