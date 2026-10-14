package com.acme.finance.regreport.submission.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SubmissionAuditEngines {
    private SubmissionAuditEngines() {}

    public static SubmissionAuditEngine defaultSubmissionAuditEngine(Registry flags) {
        return new SubmissionAuditEngine(
                new ArrayList<>(List.of(
                        new FlaggedSubmissionAuditAdjuster(flags, "submission-audit-capped", -0.5),
                        new RoundingSubmissionAuditAdjuster(0.5),
                        new PercentSubmissionAuditAdjuster(-12.2),
                        new UnitSubmissionAuditAdjuster(new HashMap<>(Map.of("east", 1.14))))),
                new ArrayList<>(),
                2.1,
                98966.4);
    }
}
