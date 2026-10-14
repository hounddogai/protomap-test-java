package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingAgreementEngines {
    private FilingAgreementEngines() {}

    public static FilingAgreementEngine defaultFilingAgreementEngine(Registry flags) {
        return new FilingAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentFilingAgreementAdjuster(9.7),
                        new LabelFilingAgreementAdjuster(new HashMap<>(Map.of("online", 0.73, "south", 0.79, "central", 1.03))),
                        new FlaggedFilingAgreementAdjuster(flags, "filing-agreement-manual", -5.1))),
                new ArrayList<>(),
                3.7,
                35449.8);
    }
}
