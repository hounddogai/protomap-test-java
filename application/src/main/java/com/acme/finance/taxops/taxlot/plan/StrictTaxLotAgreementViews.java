package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictTaxLotAgreementViews {
    private StrictTaxLotAgreementViews() {}

    public static StrictTaxLotAgreementView toStrictTaxLotAgreementView(StrictTaxLotAgreement item) {
        return new StrictTaxLotAgreementView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                item.getGlAccount(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getOwnerId(),
                Integer.toString(item.getStartsAt()),
                item.getLocale(),
                Text.truncate(item.getSource(), 120),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictTaxLotAgreementView> toStrictTaxLotAgreementViews(List<StrictTaxLotAgreement> items) {
        List<StrictTaxLotAgreementView> views = new ArrayList<>();
        for (StrictTaxLotAgreement item : items) {
            views.add(toStrictTaxLotAgreementView(item));
        }
        return views;
    }

    public static double sumStrictTaxLotAgreementView(StrictTaxLotAgreementView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedRetries = Integer.parseInt(view.retriesText());
        return parsedFxRate + (double) parsedStartsAt + (double) parsedRetries;
    }
}
