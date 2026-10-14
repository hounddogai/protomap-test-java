package com.acme.finance.taxops.taxlot.lotplan;

import java.util.List;

/** A rule a tax lot score must pass. Check returns its problems, or none. */
public interface TaxLotScoreRule {
    List<String> check(TaxLotScore item);
}
