package com.acme.finance.taxops.taxlot.batch;

import java.util.List;

/** A rule a default tax lot variance must pass. Check returns its problems, or none. */
public interface DefaultTaxLotVarianceRule {
    List<String> check(DefaultTaxLotVariance item);
}
