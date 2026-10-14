package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ProvisionSegmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("code-870", "title-75");
        ProvisionSegmentView view = ProvisionSegmentViews.toProvisionSegmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ProvisionSegmentViews.toProvisionSegmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
