package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredNexusProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredNexusProfileRequiredLabelRule rule = new TieredNexusProfileRequiredLabelRule("tiered nexus profile needs an entry");
        TieredNexusProfile item = TieredNexusProfiles.newTieredNexusProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
