package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackContractRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("code-795", "name-792");
        FallbackContractRecordView view = FallbackContractRecordViews.toFallbackContractRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackContractRecordViews.toFallbackContractRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
