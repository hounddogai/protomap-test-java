package com.acme.finance.revrec.deferral.checkpoint;

import java.util.List;

/** A rule a deferral agreement must pass. Check returns its problems, or none. */
public interface DeferralAgreementRule {
    List<String> check(DeferralAgreement item);
}
