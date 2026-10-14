package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.List;

/** A rule a elimination audit must pass. Check returns its problems, or none. */
public interface EliminationAuditRule {
    List<String> check(EliminationAudit item);
}
