package com.acme.finance.regreport.validation.proposal;

import java.util.List;

/** A rule a validation proposal must pass. Check returns its problems, or none. */
public interface ValidationProposalRule {
    List<String> check(ValidationProposal item);
}
