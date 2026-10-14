package com.acme.finance.investor.commitment.quota;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalCommitmentQuotaRules {
    private SeasonalCommitmentQuotaRules() {}

    public static SeasonalCommitmentQuotaValidator defaultSeasonalCommitmentQuotaValidator() {
        return new SeasonalCommitmentQuotaValidator(
                new ArrayList<>(List.of(
                        new SeasonalCommitmentQuotaCountryLengthRule(32),
                        new SeasonalCommitmentQuotaEntityCodeLengthRule(80),
                        new SeasonalCommitmentQuotaLabelLengthRule(86400),
                        new SeasonalCommitmentQuotaRequiredEntityCodeRule("seasonal commitment quota needs an entry"),
                        new SeasonalCommitmentQuotaRetriesRangeRule(64, 86400),
                        new SeasonalCommitmentQuotaCodePrefixRule("Q"))));
    }
}
