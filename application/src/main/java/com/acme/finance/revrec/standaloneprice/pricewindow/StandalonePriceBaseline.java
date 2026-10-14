package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.text.Text;

/** The record of a standalone price baseline and its current status. */
public final class StandalonePriceBaseline {
    private String code;
    private final String name;
    private final String contactEmail;
    private String label;
    private final String currency;
    private final String externalRef;
    private final int batchSize;
    private final String summary;
    private final int priority;
    private final String ledgerCode;
    private final String timezone;
    private StandalonePriceBaselineStatus status;

    public StandalonePriceBaseline(
            String code,
            String name,
            String contactEmail,
            String label,
            String currency,
            String externalRef,
            int batchSize,
            String summary,
            int priority,
            String ledgerCode,
            String timezone,
            StandalonePriceBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.label = label;
        this.currency = currency;
        this.externalRef = externalRef;
        this.batchSize = batchSize;
        this.summary = summary;
        this.priority = priority;
        this.ledgerCode = ledgerCode;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCurrency() {
        return currency;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getSummary() {
        return summary;
    }

    public int getPriority() {
        return priority;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getTimezone() {
        return timezone;
    }

    public StandalonePriceBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePriceBaselineStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StandalonePriceBaselineStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "standalone price baseline", code);
    }

    public double projectedValue() {
        return Math.round(((double) batchSize - (double) priority) * 100.0) / 100.0;
    }

    public StandalonePriceBaseline copy() {
        return new StandalonePriceBaseline(
                code,
                name,
                contactEmail,
                label,
                currency,
                externalRef,
                batchSize,
                summary,
                priority,
                ledgerCode,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
