package com.acme.finance.regreport.filing.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FilingScoreWorkflows {
    private FilingScoreWorkflows() {}

    public static FilingScoreService newFilingScoreService(FilingScoreStore store, Clock clock) {
        return new FilingScoreService(store, FilingScoreRules.defaultFilingScoreValidator(), clock, new ArrayList<>());
    }
}
