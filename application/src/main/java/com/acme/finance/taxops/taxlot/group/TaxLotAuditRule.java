package com.acme.finance.taxops.taxlot.group;

import java.util.List;

/** A rule a tax lot audit must pass. Check returns its problems, or none. */
public interface TaxLotAuditRule {
    List<String> check(TaxLotAudit item);
}
