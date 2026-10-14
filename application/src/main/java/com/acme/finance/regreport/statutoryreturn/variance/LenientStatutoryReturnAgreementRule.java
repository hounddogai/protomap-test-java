package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.List;

/** A rule a lenient statutory return agreement must pass. Check returns its problems, or none. */
public interface LenientStatutoryReturnAgreementRule {
    List<String> check(LenientStatutoryReturnAgreement item);
}
