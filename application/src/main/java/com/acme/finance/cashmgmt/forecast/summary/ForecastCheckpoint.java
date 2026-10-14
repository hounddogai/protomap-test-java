package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;

/** The record of a forecast checkpoint and its current status. */
public final class ForecastCheckpoint {
    private final String code;
    private final String title;
    private final String locale;
    private final double cost;
    private int revision;
    private final String ownerId;
    private final String invoiceRef;
    private final String source;
    private final String ledgerCode;
    private final String contactEmail;
    private ForecastCheckpointStatus status;

    public ForecastCheckpoint(
            String code,
            String title,
            String locale,
            double cost,
            int revision,
            String ownerId,
            String invoiceRef,
            String source,
            String ledgerCode,
            String contactEmail,
            ForecastCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.cost = cost;
        this.revision = revision;
        this.ownerId = ownerId;
        this.invoiceRef = invoiceRef;
        this.source = source;
        this.ledgerCode = ledgerCode;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public double getCost() {
        return cost;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getSource() {
        return source;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public ForecastCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastCheckpointStatus status) {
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

    public boolean canMoveTo(ForecastCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ForecastCheckpointStatus.CANCELLED;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ForecastCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "forecast checkpoint", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) revision + cost) * 100.0) / 100.0;
    }

    public ForecastCheckpoint copy() {
        return new ForecastCheckpoint(
                code,
                title,
                locale,
                cost,
                revision,
                ownerId,
                invoiceRef,
                source,
                ledgerCode,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
