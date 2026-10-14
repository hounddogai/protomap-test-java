package com.acme.finance.regreport.statutoryreturn.group;

import java.util.List;

/** A rule a statutory return audit must pass. Check returns its problems, or none. */
public interface StatutoryReturnAuditRule {
    List<String> check(StatutoryReturnAudit item);
}
