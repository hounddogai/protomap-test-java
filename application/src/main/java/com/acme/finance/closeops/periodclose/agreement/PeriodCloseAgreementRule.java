package com.acme.finance.closeops.periodclose.agreement;

import java.util.List;

/** A rule a period close agreement must pass. Check returns its problems, or none. */
public interface PeriodCloseAgreementRule {
    List<String> check(PeriodCloseAgreement item);
}
