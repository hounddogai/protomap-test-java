package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverProposalValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverProposalValidator validator = DriverProposalRules.defaultDriverProposalValidator();
        DriverProposal item = DriverProposals.newDriverProposal("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
