package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionLedgerViews {
    private CashPositionLedgerViews() {}

    public static CashPositionLedgerView toCashPositionLedgerView(CashPositionLedger item) {
        return new CashPositionLedgerView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                item.getCountry(),
                item.getRegion(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionLedgerView> toCashPositionLedgerViews(List<CashPositionLedger> items) {
        List<CashPositionLedgerView> views = new ArrayList<>();
        for (CashPositionLedger item : items) {
            views.add(toCashPositionLedgerView(item));
        }
        return views;
    }

    public static double sumCashPositionLedgerView(CashPositionLedgerView view) {
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedVersion;
    }
}
