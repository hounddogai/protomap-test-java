package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnNoticeViews {
    private TaxReturnNoticeViews() {}

    public static TaxReturnNoticeView toTaxReturnNoticeView(TaxReturnNotice item) {
        return new TaxReturnNoticeView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getDescription(), 64),
                Text.truncate(item.getCategory(), 80),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getCostCenter(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnNoticeView> toTaxReturnNoticeViews(List<TaxReturnNotice> items) {
        List<TaxReturnNoticeView> views = new ArrayList<>();
        for (TaxReturnNotice item : items) {
            views.add(toTaxReturnNoticeView(item));
        }
        return views;
    }

    public static double sumTaxReturnNoticeView(TaxReturnNoticeView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedVersion + parsedRate + parsedTaxRate;
    }
}
