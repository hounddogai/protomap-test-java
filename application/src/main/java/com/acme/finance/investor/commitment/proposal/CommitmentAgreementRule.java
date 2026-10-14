package com.acme.finance.investor.commitment.proposal;

import java.util.List;

/** A rule a commitment agreement must pass. Check returns its problems, or none. */
public interface CommitmentAgreementRule {
    List<String> check(CommitmentAgreement item);
}
