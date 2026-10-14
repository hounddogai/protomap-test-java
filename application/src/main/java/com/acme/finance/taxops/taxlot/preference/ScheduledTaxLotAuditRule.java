package com.acme.finance.taxops.taxlot.preference;

import java.util.List;

/** A rule a scheduled tax lot audit must pass. Check returns its problems, or none. */
public interface ScheduledTaxLotAuditRule {
    List<String> check(ScheduledTaxLotAudit item);
}
