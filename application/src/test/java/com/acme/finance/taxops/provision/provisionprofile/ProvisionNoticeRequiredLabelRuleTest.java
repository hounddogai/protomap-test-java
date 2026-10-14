package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ProvisionNoticeRequiredLabelRule rule = new ProvisionNoticeRequiredLabelRule("provision notice needs an entry");
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
