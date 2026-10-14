package com.acme.finance.taxops.taxlot.tier;

import java.util.List;

/** A rule a tax lot group must pass. Check returns its problems, or none. */
public interface TaxLotGroupRule {
    List<String> check(TaxLotGroup item);
}
