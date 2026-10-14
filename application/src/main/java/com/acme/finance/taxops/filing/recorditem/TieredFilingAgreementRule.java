package com.acme.finance.taxops.filing.recorditem;

import java.util.List;

/** A rule a tiered filing agreement must pass. Check returns its problems, or none. */
public interface TieredFilingAgreementRule {
    List<String> check(TieredFilingAgreement item);
}
