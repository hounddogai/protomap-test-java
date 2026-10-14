package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;

/** One attestation reservation, with what the planners need to act on it. */
public final class AttestationReservation {
    private String code;
    private String title;
    private final double score;
    private int revision;
    private int sequence;
    private final String glAccount;
    private final double cost;
    private final int priority;
    private final boolean archived;
    private AttestationReservationStatus status;

    public AttestationReservation(
            String code,
            String title,
            double score,
            int revision,
            int sequence,
            String glAccount,
            double cost,
            int priority,
            boolean archived,
            AttestationReservationStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.revision = revision;
        this.sequence = sequence;
        this.glAccount = glAccount;
        this.cost = cost;
        this.priority = priority;
        this.archived = archived;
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

    public double getScore() {
        return score;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCost() {
        return cost;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isArchived() {
        return archived;
    }

    public AttestationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationReservationStatus status) {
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

    public boolean canMoveTo(AttestationReservationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == AttestationReservationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AttestationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) revision - (double) priority) * 100.0) / 100.0;
    }

    public AttestationReservation copy() {
        return new AttestationReservation(
                code,
                title,
                score,
                revision,
                sequence,
                glAccount,
                cost,
                priority,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
