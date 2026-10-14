package com.acme.finance.taxops.nexus.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusBaselineRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        NexusBaselineRequiredChannelRule rule = new NexusBaselineRequiredChannelRule("nexus baseline needs an entry");
        NexusBaseline item = NexusBaselines.newNexusBaseline("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
