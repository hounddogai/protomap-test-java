package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LenientTemplateScheduleWorkflows {
    private LenientTemplateScheduleWorkflows() {}

    public static LenientTemplateScheduleService newLenientTemplateScheduleService(LenientTemplateScheduleStore store, Clock clock) {
        return new LenientTemplateScheduleService(
                store,
                LenientTemplateScheduleRules.defaultLenientTemplateScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}
