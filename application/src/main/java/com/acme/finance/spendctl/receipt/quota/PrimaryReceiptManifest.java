package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.text.Text;

/** One primary receipt manifest, with what the planners need to act on it. */
public final class PrimaryReceiptManifest {
    private String code;
    private final String label;
    private String checksum;
    private double maximum;
    private final String country;
    private PrimaryReceiptManifestStatus status;

    public PrimaryReceiptManifest(
            String code,
            String label,
            String checksum,
            double maximum,
            String country,
            PrimaryReceiptManifestStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.maximum = maximum;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getCountry() {
        return country;
    }

    public PrimaryReceiptManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryReceiptManifestStatus status) {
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

    public boolean canMoveTo(PrimaryReceiptManifestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PrimaryReceiptManifestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PrimaryReceiptManifestStatus.REOPENED || next == PrimaryReceiptManifestStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PrimaryReceiptManifestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryReceiptManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary receipt manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return maximum;
    }

    public PrimaryReceiptManifest copy() {
        return new PrimaryReceiptManifest(code, label, checksum, maximum, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
