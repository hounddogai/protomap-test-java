package com.acme.finance.closeops.journal.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingJournalAgreementViews {
    private RollingJournalAgreementViews() {}

    public static RollingJournalAgreementView toRollingJournalAgreementView(RollingJournalAgreement item) {
        return new RollingJournalAgreementView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getLimit()),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getAttempts()),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingJournalAgreementView> toRollingJournalAgreementViews(List<RollingJournalAgreement> items) {
        List<RollingJournalAgreementView> views = new ArrayList<>();
        for (RollingJournalAgreement item : items) {
            views.add(toRollingJournalAgreementView(item));
        }
        return views;
    }

    public static double sumRollingJournalAgreementView(RollingJournalAgreementView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedLimit = Integer.parseInt(view.limitText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedRevision + (double) parsedLimit + parsedDiscount;
    }
}
