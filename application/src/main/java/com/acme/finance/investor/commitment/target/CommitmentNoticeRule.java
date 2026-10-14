package com.acme.finance.investor.commitment.target;

import java.util.List;

/** A rule a commitment notice must pass. Check returns its problems, or none. */
public interface CommitmentNoticeRule {
    List<String> check(CommitmentNotice item);
}
