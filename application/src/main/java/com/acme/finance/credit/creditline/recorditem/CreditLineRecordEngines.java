package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CreditLineRecordEngines {
    private CreditLineRecordEngines() {}

    public static CreditLineRecordEngine defaultCreditLineRecordEngine() {
        return new CreditLineRecordEngine(
                new ArrayList<>(List.of(
                        new MinimumCreditLineRecordAdjuster(19.6),
                        new CreditLineRecordBookingDateOffsetAdjuster(1.49),
                        new RoundingCreditLineRecordAdjuster(0.05),
                        new CountryCreditLineRecordAdjuster(new HashMap<>(Map.of("north", 0.85, "west", 0.92, "online", 0.98))))),
                new ArrayList<>(),
                1.2,
                65708.1);
    }
}
