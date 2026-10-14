package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.text.Text;

/** A tax return override as the tax return team keeps it. */
public final class TaxReturnOverride {
    private final String code;
    private final String title;
    private final String summary;
    private final double maximum;
    private final String locale;
    private final double amount;
    private final String invoiceRef;
    private final int sequence;
    private int startsAt;
    private TaxReturnOverrideStatus status;

    public TaxReturnOverride(
            String code,
            String title,
            String summary,
            double maximum,
            String locale,
            double amount,
            String invoiceRef,
            int sequence,
            int startsAt,
            TaxReturnOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.maximum = maximum;
        this.locale = locale;
        this.amount = amount;
        this.invoiceRef = invoiceRef;
        this.sequence = sequence;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getLocale() {
        return locale;
    }

    public double getAmount() {
        return amount;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getSequence() {
        return sequence;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public TaxReturnOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TaxReturnOverrideStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == TaxReturnOverrideStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round((double) sequence * amount * 100.0) / 100.0;
    }

    public TaxReturnOverride copy() {
        return new TaxReturnOverride(
                code,
                title,
                summary,
                maximum,
                locale,
                amount,
                invoiceRef,
                sequence,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
