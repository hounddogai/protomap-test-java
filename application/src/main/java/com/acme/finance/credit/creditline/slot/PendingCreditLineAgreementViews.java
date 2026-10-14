package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCreditLineAgreementViews {
    private PendingCreditLineAgreementViews() {}

    public static PendingCreditLineAgreementView toPendingCreditLineAgreementView(PendingCreditLineAgreement item) {
        return new PendingCreditLineAgreementView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getSource(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getCapacity()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCreditLineAgreementView> toPendingCreditLineAgreementViews(List<PendingCreditLineAgreement> items) {
        List<PendingCreditLineAgreementView> views = new ArrayList<>();
        for (PendingCreditLineAgreement item : items) {
            views.add(toPendingCreditLineAgreementView(item));
        }
        return views;
    }

    public static double sumPendingCreditLineAgreementView(PendingCreditLineAgreementView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedPriority + (double) parsedBatchSize + parsedScore;
    }
}
