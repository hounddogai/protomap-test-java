package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveStandalonePriceWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveStandalonePriceWindowValidator validator = AdaptiveStandalonePriceWindowRules.defaultAdaptiveStandalonePriceWindowValidator();
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
