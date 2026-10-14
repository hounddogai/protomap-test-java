package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.text.Text;

/** The record of a driver manifest and its current status. */
public final class DriverManifest {
    private final String code;
    private final String name;
    private int revision;
    private final String invoiceRef;
    private final double rate;
    private String summary;
    private final boolean approved;
    private DriverManifestStatus status;

    public DriverManifest(
            String code,
            String name,
            int revision,
            String invoiceRef,
            double rate,
            String summary,
            boolean approved,
            DriverManifestStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.invoiceRef = invoiceRef;
        this.rate = rate;
        this.summary = summary;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getRate() {
        return rate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public boolean isApproved() {
        return approved;
    }

    public DriverManifestStatus getStatus() {
        return status;
    }

    public void setStatus(DriverManifestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverManifestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DriverManifestStatus.ACTIVE || next == DriverManifestStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == DriverManifestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DriverManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "driver manifest", code);
    }

    public double effectiveValue() {
        return Math.round((rate + (double) revision) * 100.0) / 100.0;
    }

    public DriverManifest copy() {
        return new DriverManifest(code, name, revision, invoiceRef, rate, summary, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
