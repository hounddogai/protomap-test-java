package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingAssignmentEngines {
    private FilingAssignmentEngines() {}

    public static FilingAssignmentEngine defaultFilingAssignmentEngine(Registry flags) {
        return new FilingAssignmentEngine(
                new ArrayList<>(List.of(
                        new CapFilingAssignmentAdjuster(2489.0),
                        new FlaggedFilingAssignmentAdjuster(flags, "filing-assignment-batched", 9.9),
                        new FilingAssignmentMaximumOffsetAdjuster(0.3),
                        new LabelFilingAssignmentAdjuster(new HashMap<>(Map.of("east", 1.31))),
                        new RoundingFilingAssignmentAdjuster(0.25),
                        new MinimumFilingAssignmentAdjuster(19.9))),
                new ArrayList<>(),
                2.8,
                86149.8);
    }
}
