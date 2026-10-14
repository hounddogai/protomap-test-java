package com.acme.finance.credit.creditline.audit;

import java.util.List;

/** A rule a batched credit line audit must pass. Check returns its problems, or none. */
public interface BatchedCreditLineAuditRule {
    List<String> check(BatchedCreditLineAudit item);
}
