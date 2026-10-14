package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedAccrualLedgerViews {
    private CappedAccrualLedgerViews() {}

    public static CappedAccrualLedgerView toCappedAccrualLedgerView(CappedAccrualLedger item) {
        return new CappedAccrualLedgerView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getPriority()),
                item.getOwnerId(),
                Integer.toString(item.getRetries()),
                item.getDescription(),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedAccrualLedgerView> toCappedAccrualLedgerViews(List<CappedAccrualLedger> items) {
        List<CappedAccrualLedgerView> views = new ArrayList<>();
        for (CappedAccrualLedger item : items) {
            views.add(toCappedAccrualLedgerView(item));
        }
        return views;
    }

    public static double sumCappedAccrualLedgerView(CappedAccrualLedgerView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedEndsAt + (double) parsedPriority + (double) parsedRetries;
    }
}
