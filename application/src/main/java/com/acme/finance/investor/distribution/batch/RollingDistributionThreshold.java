package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;

/** One rolling distribution threshold, with what the planners need to act on it. */
public final class RollingDistributionThreshold {
    private final String code;
    private final String label;
    private final String externalRef;
    private final double rate;
    private final String contactEmail;
    private final String phone;
    private final int limit;
    private final String glAccount;
    private RollingDistributionThresholdStatus status;

    public RollingDistributionThreshold(
            String code,
            String label,
            String externalRef,
            double rate,
            String contactEmail,
            String phone,
            int limit,
            String glAccount,
            RollingDistributionThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.rate = rate;
        this.contactEmail = contactEmail;
        this.phone = phone;
        this.limit = limit;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getRate() {
        return rate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getPhone() {
        return phone;
    }

    public int getLimit() {
        return limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public RollingDistributionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RollingDistributionThresholdStatus status) {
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

    public boolean canMoveTo(RollingDistributionThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RollingDistributionThresholdStatus.READY || next == RollingDistributionThresholdStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RollingDistributionThresholdStatus.DRAINING || next == RollingDistributionThresholdStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RollingDistributionThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RollingDistributionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling distribution threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round((double) limit * rate * 100.0) / 100.0;
    }

    public RollingDistributionThreshold copy() {
        return new RollingDistributionThreshold(
                code,
                label,
                externalRef,
                rate,
                contactEmail,
                phone,
                limit,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
