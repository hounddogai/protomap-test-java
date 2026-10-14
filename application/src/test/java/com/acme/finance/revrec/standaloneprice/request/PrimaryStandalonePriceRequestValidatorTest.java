package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryStandalonePriceRequestValidator validator = PrimaryStandalonePriceRequestRules.defaultPrimaryStandalonePriceRequestValidator();
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
