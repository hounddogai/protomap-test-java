package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;

/** One vendor spend segment, with what the planners need to act on it. */
public final class VendorSpendSegment {
    private final String code;
    private String label;
    private double ceiling;
    private int batchSize;
    private String contactEmail;
    private final String country;
    private final int attempts;
    private VendorSpendSegmentStatus status;

    public VendorSpendSegment(
            String code,
            String label,
            double ceiling,
            int batchSize,
            String contactEmail,
            String country,
            int attempts,
            VendorSpendSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.batchSize = batchSize;
        this.contactEmail = contactEmail;
        this.country = country;
        this.attempts = attempts;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCountry() {
        return country;
    }

    public int getAttempts() {
        return attempts;
    }

    public VendorSpendSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == VendorSpendSegmentStatus.REJECTED || next == VendorSpendSegmentStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == VendorSpendSegmentStatus.REJECTED;
            }
            case REJECTED -> {
                return next == VendorSpendSegmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) attempts - ceiling) * 100.0) / 100.0;
    }

    public VendorSpendSegment copy() {
        return new VendorSpendSegment(code, label, ceiling, batchSize, contactEmail, country, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
