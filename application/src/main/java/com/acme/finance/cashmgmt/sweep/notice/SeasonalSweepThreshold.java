package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.text.Text;

/** A seasonal sweep threshold as the sweep team keeps it. */
public final class SeasonalSweepThreshold {
    private String code;
    private final String title;
    private final String invoiceRef;
    private int version;
    private final String contactEmail;
    private int revision;
    private final String country;
    private final double ceiling;
    private final String checksum;
    private SeasonalSweepThresholdStatus status;

    public SeasonalSweepThreshold(
            String code,
            String title,
            String invoiceRef,
            int version,
            String contactEmail,
            int revision,
            String country,
            double ceiling,
            String checksum,
            SeasonalSweepThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.version = version;
        this.contactEmail = contactEmail;
        this.revision = revision;
        this.country = country;
        this.ceiling = ceiling;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCountry() {
        return country;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getChecksum() {
        return checksum;
    }

    public SeasonalSweepThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalSweepThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalSweepThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == SeasonalSweepThresholdStatus.DRAINING || next == SeasonalSweepThresholdStatus.STOPPED;
            }
            case DRAINING -> {
                return next == SeasonalSweepThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalSweepThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal sweep threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((double) version * ceiling * 100.0) / 100.0;
    }

    public SeasonalSweepThreshold copy() {
        return new SeasonalSweepThreshold(
                code,
                title,
                invoiceRef,
                version,
                contactEmail,
                revision,
                country,
                ceiling,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
