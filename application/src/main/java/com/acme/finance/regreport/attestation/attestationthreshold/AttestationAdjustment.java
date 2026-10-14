package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;

/** A attestation adjustment as the attestation team keeps it. */
public final class AttestationAdjustment {
    private final String code;
    private String label;
    private String contactEmail;
    private String reviewer;
    private double cost;
    private final String source;
    private final double threshold;
    private final String entityCode;
    private AttestationAdjustmentStatus status;

    public AttestationAdjustment(
            String code,
            String label,
            String contactEmail,
            String reviewer,
            double cost,
            String source,
            double threshold,
            String entityCode,
            AttestationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.contactEmail = contactEmail;
        this.reviewer = reviewer;
        this.cost = cost;
        this.source = source;
        this.threshold = threshold;
        this.entityCode = entityCode;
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

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getSource() {
        return source;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public AttestationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationAdjustmentStatus status) {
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

    public boolean canMoveTo(AttestationAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == AttestationAdjustmentStatus.READY || next == AttestationAdjustmentStatus.STOPPED;
            }
            case READY -> {
                return next == AttestationAdjustmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == AttestationAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AttestationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "attestation adjustment", code);
    }

    public double adjustedExposure() {
        return Math.round((threshold + cost) * 100.0) / 100.0;
    }

    public AttestationAdjustment copy() {
        return new AttestationAdjustment(
                code,
                label,
                contactEmail,
                reviewer,
                cost,
                source,
                threshold,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
