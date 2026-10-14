package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractRecordViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractRecord item = ContractRecords.newContractRecord("code-179", "label-37");
        ContractRecordView view = ContractRecordViews.toContractRecordView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractRecordViews.toContractRecordViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
