package com.acme.finance.investor.commitment.quota;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentQuotaLabelLengthRule(int maxLength) implements SeasonalCommitmentQuotaRule {
    @Override
    public List<String> check(SeasonalCommitmentQuota item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
