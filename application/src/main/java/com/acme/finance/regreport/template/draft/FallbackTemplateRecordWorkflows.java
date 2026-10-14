package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackTemplateRecordWorkflows {
    private FallbackTemplateRecordWorkflows() {}

    public static FallbackTemplateRecordManager newFallbackTemplateRecordManager(FallbackTemplateRecordStore store, Clock clock, Registry flags) {
        return new FallbackTemplateRecordManager(
                store,
                FallbackTemplateRecordRules.defaultFallbackTemplateRecordValidator(),
                clock,
                new ArrayList<>(),
                FallbackTemplateRecordEngines.defaultFallbackTemplateRecordEngine(flags));
    }
}
