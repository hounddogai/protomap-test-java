package com.acme.finance.regreport.template.exception;

import java.util.List;

/** A rule a template proposal must pass. Check returns its problems, or none. */
public interface TemplateProposalRule {
    List<String> check(TemplateProposal item);
}
