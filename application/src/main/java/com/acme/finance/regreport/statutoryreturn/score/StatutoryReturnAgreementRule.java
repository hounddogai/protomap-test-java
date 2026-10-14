package com.acme.finance.regreport.statutoryreturn.score;

import java.util.List;

/** A rule a statutory return agreement must pass. Check returns its problems, or none. */
public interface StatutoryReturnAgreementRule {
    List<String> check(StatutoryReturnAgreement item);
}
