package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveContractRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveContractRecord item = AdaptiveContractRecords.newAdaptiveContractRecord("code-324", "name-518");
        AdaptiveContractRecordView view = AdaptiveContractRecordViews.toAdaptiveContractRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveContractRecordViews.toAdaptiveContractRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
