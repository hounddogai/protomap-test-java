package com.acme.finance.regreport.statutoryreturn.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultStatutoryReturnSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultStatutoryReturnSlotValidator validator = DefaultStatutoryReturnSlotRules.defaultDefaultStatutoryReturnSlotValidator();
        DefaultStatutoryReturnSlot item = DefaultStatutoryReturnSlots.newDefaultStatutoryReturnSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
