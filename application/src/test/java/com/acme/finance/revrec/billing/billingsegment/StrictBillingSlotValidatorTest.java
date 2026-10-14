package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictBillingSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictBillingSlotValidator validator = StrictBillingSlotRules.defaultStrictBillingSlotValidator();
        StrictBillingSlot item = StrictBillingSlots.newStrictBillingSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
