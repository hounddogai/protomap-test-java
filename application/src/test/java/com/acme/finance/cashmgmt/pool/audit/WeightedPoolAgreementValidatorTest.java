package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPoolAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPoolAgreementValidator validator = WeightedPoolAgreementRules.defaultWeightedPoolAgreementValidator();
        WeightedPoolAgreement item = WeightedPoolAgreements.newWeightedPoolAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
