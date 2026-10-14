package com.acme.finance.investor.capitalcall.claim;

import java.util.List;

/** A rule a manual capital call agreement must pass. Check returns its problems, or none. */
public interface ManualCapitalCallAgreementRule {
    List<String> check(ManualCapitalCallAgreement item);
}
