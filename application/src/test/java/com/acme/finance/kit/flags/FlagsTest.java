package com.acme.finance.kit.flags;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class FlagsTest {
    @Test
    void honorsAllowLists() {
        Registry registry = Flags.newRegistry();
        registry.register(new Flag("beta", true, new AllowListStrategy(new ArrayList<>(List.of("tenant-a")))));
        assertTrue(registry.enabled("beta", "tenant-a"), "tenant-a");
        assertTrue(!registry.enabled("beta", "tenant-b"), "tenant-b");
        assertTrue(!registry.enabled("missing", "tenant-a"), "missing flag");
    }
}
