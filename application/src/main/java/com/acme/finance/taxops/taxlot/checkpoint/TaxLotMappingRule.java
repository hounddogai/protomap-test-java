package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.List;

/** A rule a tax lot mapping must pass. Check returns its problems, or none. */
public interface TaxLotMappingRule {
    List<String> check(TaxLotMapping item);
}
