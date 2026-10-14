package com.acme.finance.revrec.deferral.baseline;

import java.util.List;

/** A rule a rolling deferral audit must pass. Check returns its problems, or none. */
public interface RollingDeferralAuditRule {
    List<String> check(RollingDeferralAudit item);
}
