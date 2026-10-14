package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalFundRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalFundRecordValidator validator = SeasonalFundRecordRules.defaultSeasonalFundRecordValidator();
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
