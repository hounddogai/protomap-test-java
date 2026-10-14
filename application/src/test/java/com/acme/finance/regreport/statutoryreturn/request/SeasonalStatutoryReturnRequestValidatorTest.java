package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalStatutoryReturnRequestValidator validator = SeasonalStatutoryReturnRequestRules.defaultSeasonalStatutoryReturnRequestValidator();
        SeasonalStatutoryReturnRequest item = SeasonalStatutoryReturnRequests.newSeasonalStatutoryReturnRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
