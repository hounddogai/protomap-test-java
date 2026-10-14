package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ValidationNoticeEngines {
    private ValidationNoticeEngines() {}

    public static ValidationNoticeEngine defaultValidationNoticeEngine(Registry flags) {
        return new ValidationNoticeEngine(
                new ArrayList<>(List.of(
                        new NameValidationNoticeAdjuster(new HashMap<>(Map.of("online", 1.13, "west", 1.33))),
                        new TieredValidationNoticeAdjuster(
                                new ArrayList<>(List.of(1760.0, 2932.0, 7314.0, 7601.0)),
                                new ArrayList<>(List.of(1.0, 0.87, 1.17, 0.99))),
                        new ValidationNoticeRatioOffsetAdjuster(1.59),
                        new RoundingValidationNoticeAdjuster(0.05),
                        new PercentValidationNoticeAdjuster(-3.9),
                        new FlaggedValidationNoticeAdjuster(flags, "validation-notice-scheduled", 8.0))),
                new ArrayList<>(),
                0.2,
                80210.5);
    }
}
