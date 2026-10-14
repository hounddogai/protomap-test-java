package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.List;

/** A rule a rolling statutory return audit must pass. Check returns its problems, or none. */
public interface RollingStatutoryReturnAuditRule {
    List<String> check(RollingStatutoryReturnAudit item);
}
