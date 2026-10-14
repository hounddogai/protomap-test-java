package com.acme.finance.regreport.filing.snapshot;

import java.util.List;

/** A rule a batched filing audit must pass. Check returns its problems, or none. */
public interface BatchedFilingAuditRule {
    List<String> check(BatchedFilingAudit item);
}
