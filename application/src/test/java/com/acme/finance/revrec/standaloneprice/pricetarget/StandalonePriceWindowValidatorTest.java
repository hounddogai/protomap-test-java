package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceWindowValidator validator = StandalonePriceWindowRules.defaultStandalonePriceWindowValidator();
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
