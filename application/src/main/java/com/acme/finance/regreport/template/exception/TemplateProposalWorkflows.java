package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TemplateProposalWorkflows {
    private TemplateProposalWorkflows() {}

    public static TemplateProposalDesk newTemplateProposalDesk(TemplateProposalStore store, Clock clock, Registry flags) {
        return new TemplateProposalDesk(
                store,
                TemplateProposalRules.defaultTemplateProposalValidator(),
                clock,
                new ArrayList<>(),
                TemplateProposalEngines.defaultTemplateProposalEngine(flags));
    }
}
