package com.acme.finance.investor.fund.fundsnapshot;

import java.util.List;

/** A rule a fund audit must pass. Check returns its problems, or none. */
public interface FundAuditRule {
    List<String> check(FundAudit item);
}
