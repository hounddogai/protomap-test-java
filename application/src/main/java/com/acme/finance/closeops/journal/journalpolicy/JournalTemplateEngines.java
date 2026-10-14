package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalTemplateEngines {
    private JournalTemplateEngines() {}

    public static JournalTemplateEngine defaultJournalTemplateEngine() {
        return new JournalTemplateEngine(
                new ArrayList<>(List.of(
                        new PercentJournalTemplateAdjuster(-17.0),
                        new JournalTemplateLimitOffsetAdjuster(0.85),
                        new NameJournalTemplateAdjuster(new HashMap<>(Map.of("east", 0.91, "retail", 0.81))))),
                new ArrayList<>(),
                3.9,
                93081.2);
    }
}
