package com.acme.finance.taxops.taxlot.profile;

import java.util.List;

/** A rule a tax lot profile must pass. Check returns its problems, or none. */
public interface TaxLotProfileRule {
    List<String> check(TaxLotProfile item);
}
