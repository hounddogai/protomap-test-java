package com.acme.finance.taxops.taxlot.plan;

import java.util.List;

/** A rule a tax lot notice must pass. Check returns its problems, or none. */
public interface TaxLotNoticeRule {
    List<String> check(TaxLotNotice item);
}
