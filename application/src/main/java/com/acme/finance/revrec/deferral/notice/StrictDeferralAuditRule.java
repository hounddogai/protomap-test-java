package com.acme.finance.revrec.deferral.notice;

import java.util.List;

/** A rule a strict deferral audit must pass. Check returns its problems, or none. */
public interface StrictDeferralAuditRule {
    List<String> check(StrictDeferralAudit item);
}
