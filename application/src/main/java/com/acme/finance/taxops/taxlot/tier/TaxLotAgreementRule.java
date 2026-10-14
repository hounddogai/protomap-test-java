package com.acme.finance.taxops.taxlot.tier;

import java.util.List;

/** A rule a tax lot agreement must pass. Check returns its problems, or none. */
public interface TaxLotAgreementRule {
    List<String> check(TaxLotAgreement item);
}
