package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualStandalonePriceTierViews {
    private ManualStandalonePriceTierViews() {}

    public static ManualStandalonePriceTierView toManualStandalonePriceTierView(ManualStandalonePriceTier item) {
        return new ManualStandalonePriceTierView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getOwnerId(), 64),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualStandalonePriceTierView> toManualStandalonePriceTierViews(List<ManualStandalonePriceTier> items) {
        List<ManualStandalonePriceTierView> views = new ArrayList<>();
        for (ManualStandalonePriceTier item : items) {
            views.add(toManualStandalonePriceTierView(item));
        }
        return views;
    }

    public static double sumManualStandalonePriceTierView(ManualStandalonePriceTierView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedTaxRate + (double) parsedSequence;
    }
}
