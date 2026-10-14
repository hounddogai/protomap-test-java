package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.text.Text;

/** The record of a manual attestation segment and its current status. */
public final class ManualAttestationSegment {
    private String code;
    private String title;
    private String reviewer;
    private final int attempts;
    private final double minimum;
    private ManualAttestationSegmentStatus status;

    public ManualAttestationSegment(
            String code,
            String title,
            String reviewer,
            int attempts,
            double minimum,
            ManualAttestationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.reviewer = reviewer;
        this.attempts = attempts;
        this.minimum = minimum;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMinimum() {
        return minimum;
    }

    public ManualAttestationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAttestationSegmentStatus status) {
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

    public boolean canMoveTo(ManualAttestationSegmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ManualAttestationSegmentStatus.ACTIVE || next == ManualAttestationSegmentStatus.CLOSED;
            }
            case PENDING -> {
                return next == ManualAttestationSegmentStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualAttestationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual attestation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) attempts - minimum) * 100.0) / 100.0;
    }

    public ManualAttestationSegment copy() {
        return new ManualAttestationSegment(code, title, reviewer, attempts, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
