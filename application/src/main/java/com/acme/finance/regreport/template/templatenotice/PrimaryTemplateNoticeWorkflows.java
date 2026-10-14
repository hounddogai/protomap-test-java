package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryTemplateNoticeWorkflows {
    private PrimaryTemplateNoticeWorkflows() {}

    public static PrimaryTemplateNoticeCoordinator newPrimaryTemplateNoticeCoordinator(PrimaryTemplateNoticeStore store, Clock clock, Registry flags) {
        return new PrimaryTemplateNoticeCoordinator(
                store,
                PrimaryTemplateNoticeRules.defaultPrimaryTemplateNoticeValidator(),
                clock,
                new ArrayList<>(),
                PrimaryTemplateNoticeEngines.defaultPrimaryTemplateNoticeEngine(flags));
    }
}
