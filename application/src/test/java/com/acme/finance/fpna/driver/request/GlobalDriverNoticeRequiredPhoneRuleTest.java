package com.acme.finance.fpna.driver.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverNoticeRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        GlobalDriverNoticeRequiredPhoneRule rule = new GlobalDriverNoticeRequiredPhoneRule("global driver notice needs an entry");
        GlobalDriverNotice item = GlobalDriverNotices.newGlobalDriverNotice("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
