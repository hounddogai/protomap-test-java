package com.acme.finance.credit.covenant.covenanttarget;

import java.util.List;

/** A rule a primary covenant audit must pass. Check returns its problems, or none. */
public interface PrimaryCovenantAuditRule {
    List<String> check(PrimaryCovenantAudit item);
}
