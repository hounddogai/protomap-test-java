package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.text.Text;

/** One weighted commitment baseline, with what the planners need to act on it. */
public final class WeightedCommitmentBaseline {
    private String code;
    private final String name;
    private int capacity;
    private final int retries;
    private final boolean archived;
    private int revision;
    private double score;
    private String summary;
    private final int sequence;
    private final double floorValue;
    private WeightedCommitmentBaselineStatus status;

    public WeightedCommitmentBaseline(
            String code,
            String name,
            int capacity,
            int retries,
            boolean archived,
            int revision,
            double score,
            String summary,
            int sequence,
            double floorValue,
            WeightedCommitmentBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.retries = retries;
        this.archived = archived;
        this.revision = revision;
        this.score = score;
        this.summary = summary;
        this.sequence = sequence;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getRetries() {
        return retries;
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

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getSequence() {
        return sequence;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public WeightedCommitmentBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCommitmentBaselineStatus status) {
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

    public boolean canMoveTo(WeightedCommitmentBaselineStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == WeightedCommitmentBaselineStatus.COMPLETED || next == WeightedCommitmentBaselineStatus.CANCELLED;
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

    public void moveTo(WeightedCommitmentBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted commitment baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netVolume() {
        return Math.round((floorValue - (double) sequence) * 100.0) / 100.0;
    }

    public WeightedCommitmentBaseline copy() {
        return new WeightedCommitmentBaseline(
                code,
                name,
                capacity,
                retries,
                archived,
                revision,
                score,
                summary,
                sequence,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
