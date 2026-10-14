package com.acme.finance.credit.creditline.recorditem;

import java.util.List;

/** A rule a credit line record must pass. Check returns its problems, or none. */
public interface CreditLineRecordRule {
    List<String> check(CreditLineRecord item);
}
