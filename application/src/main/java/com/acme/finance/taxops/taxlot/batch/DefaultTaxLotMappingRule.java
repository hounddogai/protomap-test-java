package com.acme.finance.taxops.taxlot.batch;

import java.util.List;

/** A rule a default tax lot mapping must pass. Check returns its problems, or none. */
public interface DefaultTaxLotMappingRule {
    List<String> check(DefaultTaxLotMapping item);
}
