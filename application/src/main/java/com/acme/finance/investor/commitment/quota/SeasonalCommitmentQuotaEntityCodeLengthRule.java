package com.acme.finance.investor.commitment.quota;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentQuotaEntityCodeLengthRule(int maxLength) implements SeasonalCommitmentQuotaRule {
    @Override
    public List<String> check(SeasonalCommitmentQuota item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
