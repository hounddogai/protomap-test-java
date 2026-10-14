package com.acme.finance.taxops.taxlot.audit;

import java.util.List;

/** A rule a tax lot digest must pass. Check returns its problems, or none. */
public interface TaxLotDigestRule {
    List<String> check(TaxLotDigest item);
}
