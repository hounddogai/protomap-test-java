package com.acme.finance.investor.commitment.quota;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentQuotaCountryLengthRule(int maxLength) implements SeasonalCommitmentQuotaRule {
    @Override
    public List<String> check(SeasonalCommitmentQuota item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
