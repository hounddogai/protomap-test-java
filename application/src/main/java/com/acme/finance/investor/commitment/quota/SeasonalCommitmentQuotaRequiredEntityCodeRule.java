package com.acme.finance.investor.commitment.quota;

import java.util.ArrayList;
import java.util.List;

public record SeasonalCommitmentQuotaRequiredEntityCodeRule(String message) implements SeasonalCommitmentQuotaRule {
    @Override
    public List<String> check(SeasonalCommitmentQuota item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
