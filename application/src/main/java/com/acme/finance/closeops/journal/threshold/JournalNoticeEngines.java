package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class JournalNoticeEngines {
    private JournalNoticeEngines() {}

    public static JournalNoticeEngine defaultJournalNoticeEngine(Registry flags) {
        return new JournalNoticeEngine(
                new ArrayList<>(List.of(
                        new FlaggedJournalNoticeAdjuster(flags, "journal-notice-manual", 6.1),
                        new CapJournalNoticeAdjuster(39670.0),
                        new MinimumJournalNoticeAdjuster(4.9),
                        new RoundingJournalNoticeAdjuster(0.5),
                        new PercentJournalNoticeAdjuster(23.4),
                        new TitleJournalNoticeAdjuster(new HashMap<>(Map.of("online", 0.73, "west", 1.02, "north", 1.07))))),
                new ArrayList<>(),
                1.3,
                10805.6);
    }
}
