package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TemplateScoreEngines {
    private TemplateScoreEngines() {}

    public static TemplateScoreEngine defaultTemplateScoreEngine(Registry flags) {
        return new TemplateScoreEngine(
                new ArrayList<>(List.of(
                        new MinimumTemplateScoreAdjuster(35.1),
                        new TemplateScoreDiscountOffsetAdjuster(1.87),
                        new TieredTemplateScoreAdjuster(
                                new ArrayList<>(List.of(1079.0, 7797.0, 9710.0)),
                                new ArrayList<>(List.of(0.8, 0.84, 0.84))),
                        new PercentTemplateScoreAdjuster(-1.9),
                        new FlaggedTemplateScoreAdjuster(flags, "template-score-manual", 9.5))),
                new ArrayList<>(),
                2.5,
                16101.3);
    }
}
