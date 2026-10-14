package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.text.Text;

/** A adaptive attestation policy. Its code is unique within a tenant. */
public final class AdaptiveAttestationPolicy {
    private String code;
    private final String label;
    private final String checksum;
    private final int bookingDate;
    private final String segment;
    private final double floorValue;
    private final String description;
    private int sequence;
    private final String entityCode;
    private final String title;
    private AdaptiveAttestationPolicyStatus status;

    public AdaptiveAttestationPolicy(
            String code,
            String label,
            String checksum,
            int bookingDate,
            String segment,
            double floorValue,
            String description,
            int sequence,
            String entityCode,
            String title,
            AdaptiveAttestationPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.bookingDate = bookingDate;
        this.segment = segment;
        this.floorValue = floorValue;
        this.description = description;
        this.sequence = sequence;
        this.entityCode = entityCode;
        this.title = title;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSegment() {
        return segment;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getDescription() {
        return description;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getTitle() {
        return title;
    }

    public AdaptiveAttestationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAttestationPolicyStatus status) {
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

    public boolean canMoveTo(AdaptiveAttestationPolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == AdaptiveAttestationPolicyStatus.COMPLETED || next == AdaptiveAttestationPolicyStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == AdaptiveAttestationPolicyStatus.COMPLETED || next == AdaptiveAttestationPolicyStatus.CANCELLED;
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

    public void moveTo(AdaptiveAttestationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive attestation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive attestation policy", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) bookingDate - (double) sequence) * 100.0) / 100.0;
    }

    public AdaptiveAttestationPolicy copy() {
        return new AdaptiveAttestationPolicy(
                code,
                label,
                checksum,
                bookingDate,
                segment,
                floorValue,
                description,
                sequence,
                entityCode,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
