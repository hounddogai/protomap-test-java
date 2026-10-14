package com.acme.finance.taxops.taxlot.request;

import java.util.List;

/** A rule a tax lot request must pass. Check returns its problems, or none. */
public interface TaxLotRequestRule {
    List<String> check(TaxLotRequest item);
}
