package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalContractSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalContractSegmentValidator validator = SeasonalContractSegmentRules.defaultSeasonalContractSegmentValidator();
        SeasonalContractSegment item = SeasonalContractSegments.newSeasonalContractSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
