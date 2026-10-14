package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractNotice item = ContractNotices.newContractNotice("code-508", "name-693");
        ContractNoticeView view = ContractNoticeViews.toContractNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractNoticeViews.toContractNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
