package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualCommitmentRecordRequiredLocaleRule(String message) implements ManualCommitmentRecordRule {
    @Override
    public List<String> check(ManualCommitmentRecord item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
