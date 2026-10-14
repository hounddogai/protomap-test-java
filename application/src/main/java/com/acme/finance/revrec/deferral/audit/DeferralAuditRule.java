package com.acme.finance.revrec.deferral.audit;

import java.util.List;

/** A rule a deferral audit must pass. Check returns its problems, or none. */
public interface DeferralAuditRule {
    List<String> check(DeferralAudit item);
}
