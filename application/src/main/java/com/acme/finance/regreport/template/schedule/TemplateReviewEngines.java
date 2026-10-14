package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplateReviewEngines {
    private TemplateReviewEngines() {}

    public static TemplateReviewEngine defaultTemplateReviewEngine(Registry flags) {
        return new TemplateReviewEngine(
                new ArrayList<>(List.of(
                        new PercentTemplateReviewAdjuster(2.3),
                        new CapTemplateReviewAdjuster(27542.0),
                        new MinimumTemplateReviewAdjuster(17.1),
                        new FlaggedTemplateReviewAdjuster(flags, "template-review-seasonal", 5.6),
                        new TemplateReviewCeilingOffsetAdjuster(1.95),
                        new RoundingTemplateReviewAdjuster(0.05))),
                new ArrayList<>(),
                3.5,
                29482.2);
    }
}
