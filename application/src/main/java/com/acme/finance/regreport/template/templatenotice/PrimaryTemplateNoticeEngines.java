package com.acme.finance.regreport.template.templatenotice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryTemplateNoticeEngines {
    private PrimaryTemplateNoticeEngines() {}

    public static PrimaryTemplateNoticeEngine defaultPrimaryTemplateNoticeEngine(Registry flags) {
        return new PrimaryTemplateNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedPrimaryTemplateNoticeAdjuster(flags, "primary-template-notice-rolling", 8.7),
                        new MinimumPrimaryTemplateNoticeAdjuster(29.8),
                        new TieredPrimaryTemplateNoticeAdjuster(
                                new ArrayList<>(List.of(521.0, 4004.0, 8640.0)),
                                new ArrayList<>(List.of(1.16, 0.94, 0.99))),
                        new CapPrimaryTemplateNoticeAdjuster(20491.0))),
                new ArrayList<>(),
                4.4,
                11899.9);
    }
}
