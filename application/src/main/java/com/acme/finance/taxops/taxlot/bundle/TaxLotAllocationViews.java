package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotAllocationViews {
    private TaxLotAllocationViews() {}

    public static TaxLotAllocationView toTaxLotAllocationView(TaxLotAllocation item) {
        return new TaxLotAllocationView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getSummary(),
                item.getLedgerCode(),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotAllocationView> toTaxLotAllocationViews(List<TaxLotAllocation> items) {
        List<TaxLotAllocationView> views = new ArrayList<>();
        for (TaxLotAllocation item : items) {
            views.add(toTaxLotAllocationView(item));
        }
        return views;
    }

    public static double sumTaxLotAllocationView(TaxLotAllocationView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
