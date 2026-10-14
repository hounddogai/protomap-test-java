package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.text.Text;

/** One scheduled limit breach entry, with what the planners need to act on it. */
public final class ScheduledLimitBreachEntry {
    private final String code;
    private final String title;
    private final int valueDate;
    private final String fiscalPeriod;
    private final String invoiceRef;
    private final int capacity;
    private final String ledgerCode;
    private final double rate;
    private ScheduledLimitBreachEntryStatus status;

    public ScheduledLimitBreachEntry(
            String code,
            String title,
            int valueDate,
            String fiscalPeriod,
            String invoiceRef,
            int capacity,
            String ledgerCode,
            double rate,
            ScheduledLimitBreachEntryStatus status) {
        this.code = code;
        this.title = title;
        this.valueDate = valueDate;
        this.fiscalPeriod = fiscalPeriod;
        this.invoiceRef = invoiceRef;
        this.capacity = capacity;
        this.ledgerCode = ledgerCode;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getRate() {
        return rate;
    }

    public ScheduledLimitBreachEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledLimitBreachEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledLimitBreachEntryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ScheduledLimitBreachEntryStatus.DONE;
            }
            case RUNNING -> {
                return next == ScheduledLimitBreachEntryStatus.FAILED;
            }
            case DONE -> {
                return next == ScheduledLimitBreachEntryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledLimitBreachEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled limit breach entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedVolume() {
        return Math.round((double) capacity * rate * 100.0) / 100.0;
    }

    public ScheduledLimitBreachEntry copy() {
        return new ScheduledLimitBreachEntry(
                code,
                title,
                valueDate,
                fiscalPeriod,
                invoiceRef,
                capacity,
                ledgerCode,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
