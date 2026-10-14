package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictStatutoryReturnLedgerViews {
    private StrictStatutoryReturnLedgerViews() {}

    public static StrictStatutoryReturnLedgerView toStrictStatutoryReturnLedgerView(StrictStatutoryReturnLedger item) {
        return new StrictStatutoryReturnLedgerView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getCostCenter(),
                Text.truncate(item.getChecksum(), 64),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictStatutoryReturnLedgerView> toStrictStatutoryReturnLedgerViews(List<StrictStatutoryReturnLedger> items) {
        List<StrictStatutoryReturnLedgerView> views = new ArrayList<>();
        for (StrictStatutoryReturnLedger item : items) {
            views.add(toStrictStatutoryReturnLedgerView(item));
        }
        return views;
    }

    public static double sumStrictStatutoryReturnLedgerView(StrictStatutoryReturnLedgerView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return parsedThreshold + (double) parsedBatchSize;
    }
}
