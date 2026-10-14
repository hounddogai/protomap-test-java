package com.acme.finance.investor.commitment.mapping;

import java.util.List;

/** A rule a commitment quota must pass. Check returns its problems, or none. */
public interface CommitmentQuotaRule {
    List<String> check(CommitmentQuota item);
}
