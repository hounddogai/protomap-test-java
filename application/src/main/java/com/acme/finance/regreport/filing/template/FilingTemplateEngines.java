package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingTemplateEngines {
    private FilingTemplateEngines() {}

    public static FilingTemplateEngine defaultFilingTemplateEngine(Registry flags) {
        return new FilingTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumFilingTemplateAdjuster(20.9),
                        new FilingTemplateQuantityOffsetAdjuster(0.71),
                        new RoundingFilingTemplateAdjuster(1.0),
                        new TitleFilingTemplateAdjuster(new HashMap<>(Map.of("online", 1.1, "east", 0.73, "retail", 1.25))),
                        new FlaggedFilingTemplateAdjuster(flags, "filing-template-capped", -1.4),
                        new TieredFilingTemplateAdjuster(
                                new ArrayList<>(List.of(4969.0, 5186.0, 7190.0)),
                                new ArrayList<>(List.of(0.8, 1.2, 1.12))))),
                new ArrayList<>(),
                3.1,
                86823.7);
    }
}
