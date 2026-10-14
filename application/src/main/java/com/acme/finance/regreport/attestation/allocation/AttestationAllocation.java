package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.text.Text;

/** One attestation allocation, with what the planners need to act on it. */
public final class AttestationAllocation {
    private final String code;
    private final String title;
    private final boolean archived;
    private int revision;
    private final String segment;
    private final String region;
    private final int attempts;
    private final double amount;
    private final double maximum;
    private final int version;
    private final String timezone;
    private AttestationAllocationStatus status;

    public AttestationAllocation(
            String code,
            String title,
            boolean archived,
            int revision,
            String segment,
            String region,
            int attempts,
            double amount,
            double maximum,
            int version,
            String timezone,
            AttestationAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.revision = revision;
        this.segment = segment;
        this.region = region;
        this.attempts = attempts;
        this.amount = amount;
        this.maximum = maximum;
        this.version = version;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getSegment() {
        return segment;
    }

    public String getRegion() {
        return region;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getAmount() {
        return amount;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getVersion() {
        return version;
    }

    public String getTimezone() {
        return timezone;
    }

    public AttestationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationAllocationStatus status) {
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

    public boolean canMoveTo(AttestationAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AttestationAllocationStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == AttestationAllocationStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AttestationAllocationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AttestationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedValue() {
        return Math.round((double) version * maximum * 100.0) / 100.0;
    }

    public AttestationAllocation copy() {
        return new AttestationAllocation(
                code,
                title,
                archived,
                revision,
                segment,
                region,
                attempts,
                amount,
                maximum,
                version,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
