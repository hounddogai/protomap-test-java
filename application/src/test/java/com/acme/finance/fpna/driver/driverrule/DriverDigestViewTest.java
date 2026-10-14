package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DriverDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DriverDigest item = DriverDigests.newDriverDigest("code-594", "label-78");
        DriverDigestView view = DriverDigestViews.toDriverDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DriverDigestViews.toDriverDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
