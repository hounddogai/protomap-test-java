package com.acme.finance.taxops.taxlot.group;

import java.util.List;

/** A rule a default tax lot group must pass. Check returns its problems, or none. */
public interface DefaultTaxLotGroupRule {
    List<String> check(DefaultTaxLotGroup item);
}
