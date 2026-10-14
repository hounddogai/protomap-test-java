package com.acme.finance.investor.commitment.baseline;

import java.util.List;

/** A rule a commitment audit must pass. Check returns its problems, or none. */
public interface CommitmentAuditRule {
    List<String> check(CommitmentAudit item);
}
