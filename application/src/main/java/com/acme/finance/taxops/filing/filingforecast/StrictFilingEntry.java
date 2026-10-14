package com.acme.finance.taxops.filing.filingforecast;

import com.acme.finance.kit.text.Text;

/** The record of a strict filing entry and its current status. */
public final class StrictFilingEntry {
    private final String code;
    private final String title;
    private final String label;
    private int revision;
    private final double amount;
    private final String currency;
    private final double maximum;
    private final String counterparty;
    private StrictFilingEntryStatus status;

    public StrictFilingEntry(
            String code,
            String title,
            String label,
            int revision,
            double amount,
            String currency,
            double maximum,
            String counterparty,
            StrictFilingEntryStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.revision = revision;
        this.amount = amount;
        this.currency = currency;
        this.maximum = maximum;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public StrictFilingEntryStatus getStatus() {
        return status;
    }

    public void setStatus(StrictFilingEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictFilingEntryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StrictFilingEntryStatus.PUBLISHED || next == StrictFilingEntryStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictFilingEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict filing entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round(amount * (double) revision * 100.0) / 100.0;
    }

    public StrictFilingEntry copy() {
        return new StrictFilingEntry(code, title, label, revision, amount, currency, maximum, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
