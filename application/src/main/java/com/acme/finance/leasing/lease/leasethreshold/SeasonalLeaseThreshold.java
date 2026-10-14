package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal lease threshold and its current status. */
public final class SeasonalLeaseThreshold {
    private String code;
    private String label;
    private int version;
    private final double interestRate;
    private String segment;
    private SeasonalLeaseThresholdStatus status;

    public SeasonalLeaseThreshold(
            String code,
            String label,
            int version,
            double interestRate,
            String segment,
            SeasonalLeaseThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.interestRate = interestRate;
        this.segment = segment;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public SeasonalLeaseThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalLeaseThresholdStatus status) {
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

    public boolean canMoveTo(SeasonalLeaseThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalLeaseThresholdStatus.APPROVED;
            }
            case APPROVED -> {
                return next == SeasonalLeaseThresholdStatus.REJECTED || next == SeasonalLeaseThresholdStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == SeasonalLeaseThresholdStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(SeasonalLeaseThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal lease threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round((interestRate - (double) version) * 100.0) / 100.0;
    }

    public SeasonalLeaseThreshold copy() {
        return new SeasonalLeaseThreshold(code, label, version, interestRate, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
