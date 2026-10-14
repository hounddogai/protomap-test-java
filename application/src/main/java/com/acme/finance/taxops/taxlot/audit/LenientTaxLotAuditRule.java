package com.acme.finance.taxops.taxlot.audit;

import java.util.List;

/** A rule a lenient tax lot audit must pass. Check returns its problems, or none. */
public interface LenientTaxLotAuditRule {
    List<String> check(LenientTaxLotAudit item);
}
