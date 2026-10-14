package com.acme.finance.closeops.elimination.audit;

import java.util.List;

/** A rule a lenient elimination audit must pass. Check returns its problems, or none. */
public interface LenientEliminationAuditRule {
    List<String> check(LenientEliminationAudit item);
}
