package com.acme.finance.investor.fund.fundsnapshot;

import java.util.List;

/** A rule a adaptive fund audit must pass. Check returns its problems, or none. */
public interface AdaptiveFundAuditRule {
    List<String> check(AdaptiveFundAudit item);
}
