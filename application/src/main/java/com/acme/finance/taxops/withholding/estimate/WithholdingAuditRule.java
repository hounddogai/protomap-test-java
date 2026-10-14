package com.acme.finance.taxops.withholding.estimate;

import java.util.List;

/** A rule a withholding audit must pass. Check returns its problems, or none. */
public interface WithholdingAuditRule {
    List<String> check(WithholdingAudit item);
}
