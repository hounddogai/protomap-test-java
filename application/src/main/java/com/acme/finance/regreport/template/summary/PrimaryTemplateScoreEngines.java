package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryTemplateScoreEngines {
    private PrimaryTemplateScoreEngines() {}

    public static PrimaryTemplateScoreEngine defaultPrimaryTemplateScoreEngine(Registry flags) {
        return new PrimaryTemplateScoreEngine(
                new ArrayList<>(List.of(
                        new RoundingPrimaryTemplateScoreAdjuster(5.0),
                        new TitlePrimaryTemplateScoreAdjuster(
                                new HashMap<>(Map.of("north", 1.11, "south", 1.33, "retail", 1.04))),
                        new TieredPrimaryTemplateScoreAdjuster(
                                new ArrayList<>(List.of(2183.0, 7947.0, 9632.0)),
                                new ArrayList<>(List.of(1.01, 0.88, 1.02))),
                        new CapPrimaryTemplateScoreAdjuster(10510.0),
                        new FlaggedPrimaryTemplateScoreAdjuster(flags, "primary-template-score-lenient", -6.7),
                        new PercentPrimaryTemplateScoreAdjuster(-8.9))),
                new ArrayList<>(),
                0.4,
                49547.8);
    }
}
