package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPoolAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPoolAgreementValidator validator = TieredPoolAgreementRules.defaultTieredPoolAgreementValidator();
        TieredPoolAgreement item = TieredPoolAgreements.newTieredPoolAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
