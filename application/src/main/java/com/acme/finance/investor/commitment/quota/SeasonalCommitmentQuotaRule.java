package com.acme.finance.investor.commitment.quota;

import java.util.List;

/** A rule a seasonal commitment quota must pass. Check returns its problems, or none. */
public interface SeasonalCommitmentQuotaRule {
    List<String> check(SeasonalCommitmentQuota item);
}
