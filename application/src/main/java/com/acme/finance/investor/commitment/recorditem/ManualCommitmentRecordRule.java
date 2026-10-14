package com.acme.finance.investor.commitment.recorditem;

import java.util.List;

/** A rule a manual commitment record must pass. Check returns its problems, or none. */
public interface ManualCommitmentRecordRule {
    List<String> check(ManualCommitmentRecord item);
}
