package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingNavDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("code-967", "label-272");
        RollingNavDigestView view = RollingNavDigestViews.toRollingNavDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingNavDigestViews.toRollingNavDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
