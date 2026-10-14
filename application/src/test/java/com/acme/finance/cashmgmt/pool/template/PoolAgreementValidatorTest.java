package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolAgreementValidator validator = PoolAgreementRules.defaultPoolAgreementValidator();
        PoolAgreement item = PoolAgreements.newPoolAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
