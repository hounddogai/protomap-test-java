package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepAgreementViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepAgreement item = SweepAgreements.newSweepAgreement("code-971", "label-738");
        SweepAgreementView view = SweepAgreementViews.toSweepAgreementView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepAgreementViews.toSweepAgreementViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
