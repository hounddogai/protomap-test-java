package com.acme.finance.investor.commitment.audit;

import java.util.List;

/** A rule a default commitment audit must pass. Check returns its problems, or none. */
public interface DefaultCommitmentAuditRule {
    List<String> check(DefaultCommitmentAudit item);
}
