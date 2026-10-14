package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.text.Text;

/** The record of a renewal forecast and its current status. */
public final class RenewalForecast {
    private final String code;
    private String label;
    private int batchSize;
    private final String currency;
    private String name;
    private double ratio;
    private final String title;
    private final boolean archived;
    private final int sequence;
    private final String invoiceRef;
    private RenewalForecastStatus status;

    public RenewalForecast(
            String code,
            String label,
            int batchSize,
            String currency,
            String name,
            double ratio,
            String title,
            boolean archived,
            int sequence,
            String invoiceRef,
            RenewalForecastStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.currency = currency;
        this.name = name;
        this.ratio = ratio;
        this.title = title;
        this.archived = archived;
        this.sequence = sequence;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getCurrency() {
        return currency;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getSequence() {
        return sequence;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public RenewalForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalForecastStatus status) {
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

    public boolean canMoveTo(RenewalForecastStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RenewalForecastStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RenewalForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "renewal forecast", code);
    }

    public double effectiveVolume() {
        return Math.round((double) sequence * (double) batchSize * 100.0) / 100.0;
    }

    public RenewalForecast copy() {
        return new RenewalForecast(
                code,
                label,
                batchSize,
                currency,
                name,
                ratio,
                title,
                archived,
                sequence,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
