package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualTemplateEngines {
    private AccrualTemplateEngines() {}

    public static AccrualTemplateEngine defaultAccrualTemplateEngine() {
        return new AccrualTemplateEngine(
                new ArrayList<>(List.of(
                        new MinimumAccrualTemplateAdjuster(0.2),
                        new RoundingAccrualTemplateAdjuster(5.0),
                        new NameAccrualTemplateAdjuster(new HashMap<>(Map.of("south", 1.09))))),
                new ArrayList<>(),
                0.3,
                45475.6);
    }
}
