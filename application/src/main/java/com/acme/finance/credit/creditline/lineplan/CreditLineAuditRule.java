package com.acme.finance.credit.creditline.lineplan;

import java.util.List;

/** A rule a credit line audit must pass. Check returns its problems, or none. */
public interface CreditLineAuditRule {
    List<String> check(CreditLineAudit item);
}
