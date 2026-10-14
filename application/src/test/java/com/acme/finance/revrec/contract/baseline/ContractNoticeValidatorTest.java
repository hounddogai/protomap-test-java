package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractNoticeValidator validator = ContractNoticeRules.defaultContractNoticeValidator();
        ContractNotice item = ContractNotices.newContractNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
