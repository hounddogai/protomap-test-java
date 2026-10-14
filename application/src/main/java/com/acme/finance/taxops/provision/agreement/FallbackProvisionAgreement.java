package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a fallback provision agreement and its current status. */
public final class FallbackProvisionAgreement {
    private final String code;
    private final String label;
    private final double exposure;
    private final String description;
    private final double threshold;
    private final String channel;
    private final String ownerId;
    private FallbackProvisionAgreementStatus status;

    public FallbackProvisionAgreement(
            String code,
            String label,
            double exposure,
            String description,
            double threshold,
            String channel,
            String ownerId,
            FallbackProvisionAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.description = description;
        this.threshold = threshold;
        this.channel = channel;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public String getDescription() {
        return description;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getChannel() {
        return channel;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public FallbackProvisionAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackProvisionAgreementStatus status) {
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

    public boolean canMoveTo(FallbackProvisionAgreementStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == FallbackProvisionAgreementStatus.ACTIVE;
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
                return next == FallbackProvisionAgreementStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FallbackProvisionAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback provision agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(exposure * threshold * 100.0) / 100.0;
    }

    public FallbackProvisionAgreement copy() {
        return new FallbackProvisionAgreement(code, label, exposure, description, threshold, channel, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
