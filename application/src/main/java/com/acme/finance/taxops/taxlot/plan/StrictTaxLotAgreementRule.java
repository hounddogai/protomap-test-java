package com.acme.finance.taxops.taxlot.plan;

import java.util.List;

/** A rule a strict tax lot agreement must pass. Check returns its problems, or none. */
public interface StrictTaxLotAgreementRule {
    List<String> check(StrictTaxLotAgreement item);
}
