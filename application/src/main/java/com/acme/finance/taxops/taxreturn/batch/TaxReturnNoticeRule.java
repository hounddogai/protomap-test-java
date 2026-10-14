package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;

/** A rule a tax return notice must pass. Check returns its problems, or none. */
public interface TaxReturnNoticeRule {
    List<String> check(TaxReturnNotice item);
}
