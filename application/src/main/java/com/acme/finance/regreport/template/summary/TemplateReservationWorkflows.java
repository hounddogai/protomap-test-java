package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TemplateReservationWorkflows {
    private TemplateReservationWorkflows() {}

    public static TemplateReservationCoordinator newTemplateReservationCoordinator(TemplateReservationStore store, Clock clock) {
        return new TemplateReservationCoordinator(
                store,
                TemplateReservationRules.defaultTemplateReservationValidator(),
                clock,
                new ArrayList<>());
    }
}
