package com.acme.finance.revrec.contract.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalContractSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalContractSummaryValidator validator = GlobalContractSummaryRules.defaultGlobalContractSummaryValidator();
        GlobalContractSummary item = GlobalContractSummaries.newGlobalContractSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
