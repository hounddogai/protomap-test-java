package com.acme.finance.leasing.renewal.window;

import java.util.List;

/** A rule a renewal proposal must pass. Check returns its problems, or none. */
public interface RenewalProposalRule {
    List<String> check(RenewalProposal item);
}
