package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackTemplateRecordEngines {
    private FallbackTemplateRecordEngines() {}

    public static FallbackTemplateRecordEngine defaultFallbackTemplateRecordEngine(Registry flags) {
        return new FallbackTemplateRecordEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackTemplateRecordAdjuster(flags, "fallback-template-record-scheduled", 7.7),
                        new RoundingFallbackTemplateRecordAdjuster(5.0),
                        new CapFallbackTemplateRecordAdjuster(32050.0))),
                new ArrayList<>(),
                4.6,
                50367.9);
    }
}
