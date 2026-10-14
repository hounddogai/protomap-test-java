package com.acme.finance.investor.capitalcall.cycle;

import java.util.List;

/** A rule a capital call audit must pass. Check returns its problems, or none. */
public interface CapitalCallAuditRule {
    List<String> check(CapitalCallAudit item);
}
