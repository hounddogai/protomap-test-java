package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScenarioRecordRequiredCodeRule rule = new ScenarioRecordRequiredCodeRule("scenario record needs this field");
        ScenarioRecord item = ScenarioRecords.newScenarioRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
