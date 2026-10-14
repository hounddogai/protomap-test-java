package com.acme.finance.taxops.filing.audit;

import java.util.List;

/** A rule a filing agreement must pass. Check returns its problems, or none. */
public interface FilingAgreementRule {
    List<String> check(FilingAgreement item);
}
