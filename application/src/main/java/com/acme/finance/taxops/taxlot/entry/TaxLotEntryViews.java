package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotEntryViews {
    private TaxLotEntryViews() {}

    public static TaxLotEntryView toTaxLotEntryView(TaxLotEntry item) {
        return new TaxLotEntryView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getVersion()),
                item.getLabel(),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotEntryView> toTaxLotEntryViews(List<TaxLotEntry> items) {
        List<TaxLotEntryView> views = new ArrayList<>();
        for (TaxLotEntry item : items) {
            views.add(toTaxLotEntryView(item));
        }
        return views;
    }

    public static double sumTaxLotEntryView(TaxLotEntryView view) {
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedVersion;
    }
}
