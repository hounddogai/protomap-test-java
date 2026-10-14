package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalVarianceAgreementViews {
    private RegionalVarianceAgreementViews() {}

    public static RegionalVarianceAgreementView toRegionalVarianceAgreementView(RegionalVarianceAgreement item) {
        return new RegionalVarianceAgreementView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getInvoiceRef(), 80),
                Integer.toString(item.getRetries()),
                item.getLedgerCode(),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getCountry(), 64),
                item.getCurrency(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalVarianceAgreementView> toRegionalVarianceAgreementViews(List<RegionalVarianceAgreement> items) {
        List<RegionalVarianceAgreementView> views = new ArrayList<>();
        for (RegionalVarianceAgreement item : items) {
            views.add(toRegionalVarianceAgreementView(item));
        }
        return views;
    }

    public static double sumRegionalVarianceAgreementView(RegionalVarianceAgreementView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRetries + (double) parsedEndsAt + (double) parsedRevision;
    }
}
