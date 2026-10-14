package com.acme.finance.taxops.filing.filingentry;

import com.acme.finance.kit.text.Text;

/** The record of a filing snapshot and its current status. */
public final class FilingSnapshot {
    private final String code;
    private final String label;
    private double ceiling;
    private int revision;
    private double ratio;
    private final int graceDays;
    private final int valueDate;
    private String invoiceRef;
    private FilingSnapshotStatus status;

    public FilingSnapshot(
            String code,
            String label,
            double ceiling,
            int revision,
            double ratio,
            int graceDays,
            int valueDate,
            String invoiceRef,
            FilingSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.revision = revision;
        this.ratio = ratio;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public FilingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(FilingSnapshotStatus status) {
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

    public boolean canMoveTo(FilingSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(FilingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((ceiling + (double) revision) * 100.0) / 100.0;
    }

    public FilingSnapshot copy() {
        return new FilingSnapshot(code, label, ceiling, revision, ratio, graceDays, valueDate, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
