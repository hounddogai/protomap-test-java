package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictStatutoryReturnDraftApprovalLimitRangeRule(
        double min,
        double max) implements StrictStatutoryReturnDraftRule {
    @Override
    public List<String> check(StrictStatutoryReturnDraft item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
