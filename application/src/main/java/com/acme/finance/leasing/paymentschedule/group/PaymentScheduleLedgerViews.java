package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PaymentScheduleLedgerViews {
    private PaymentScheduleLedgerViews() {}

    public static PaymentScheduleLedgerView toPaymentScheduleLedgerView(PaymentScheduleLedger item) {
        return new PaymentScheduleLedgerView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getCategory(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getSequence()),
                item.getCostCenter(),
                item.getGlAccount(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getCapacity()),
                item.getCurrency(),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PaymentScheduleLedgerView> toPaymentScheduleLedgerViews(List<PaymentScheduleLedger> items) {
        List<PaymentScheduleLedgerView> views = new ArrayList<>();
        for (PaymentScheduleLedger item : items) {
            views.add(toPaymentScheduleLedgerView(item));
        }
        return views;
    }

    public static double sumPaymentScheduleLedgerView(PaymentScheduleLedgerView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedRevision + (double) parsedSequence + (double) parsedVersion;
    }
}
