package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplateNoticeEngines {
    private TemplateNoticeEngines() {}

    public static TemplateNoticeEngine defaultTemplateNoticeEngine(Registry flags) {
        return new TemplateNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedTemplateNoticeAdjuster(flags, "template-notice-capped", -2.9),
                        new RoundingTemplateNoticeAdjuster(0.05),
                        new CapTemplateNoticeAdjuster(2933.0))),
                new ArrayList<>(),
                4.0,
                72490.3);
    }
}
