package com.acme.finance.regreport.submission.reservation;

import com.acme.finance.kit.text.Text;

/** A submission snapshot as the submission team keeps it. */
public final class SubmissionSnapshot {
    private final String code;
    private String name;
    private final String description;
    private String country;
    private final String currency;
    private int sequence;
    private SubmissionSnapshotStatus status;

    public SubmissionSnapshot(
            String code,
            String name,
            String description,
            String country,
            String currency,
            int sequence,
            SubmissionSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.country = country;
        this.currency = currency;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrency() {
        return currency;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public SubmissionSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionSnapshotStatus status) {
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

    public boolean canMoveTo(SubmissionSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SubmissionSnapshotStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == SubmissionSnapshotStatus.COMPLETED || next == SubmissionSnapshotStatus.CANCELLED;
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

    public void moveTo(SubmissionSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public SubmissionSnapshot copy() {
        return new SubmissionSnapshot(code, name, description, country, currency, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
