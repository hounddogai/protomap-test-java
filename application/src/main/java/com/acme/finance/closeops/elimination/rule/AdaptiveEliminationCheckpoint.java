package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;

/** A adaptive elimination checkpoint as the elimination team keeps it. */
public final class AdaptiveEliminationCheckpoint {
    private String code;
    private final String label;
    private double rate;
    private final String reviewer;
    private String ownerId;
    private final String fiscalPeriod;
    private final boolean pinned;
    private AdaptiveEliminationCheckpointStatus status;

    public AdaptiveEliminationCheckpoint(
            String code,
            String label,
            double rate,
            String reviewer,
            String ownerId,
            String fiscalPeriod,
            boolean pinned,
            AdaptiveEliminationCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.reviewer = reviewer;
        this.ownerId = ownerId;
        this.fiscalPeriod = fiscalPeriod;
        this.pinned = pinned;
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

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isPinned() {
        return pinned;
    }

    public AdaptiveEliminationCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveEliminationCheckpointStatus status) {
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

    public boolean canMoveTo(AdaptiveEliminationCheckpointStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == AdaptiveEliminationCheckpointStatus.SUSPENDED || next == AdaptiveEliminationCheckpointStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AdaptiveEliminationCheckpointStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveEliminationCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive elimination checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return rate;
    }

    public AdaptiveEliminationCheckpoint copy() {
        return new AdaptiveEliminationCheckpoint(code, label, rate, reviewer, ownerId, fiscalPeriod, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
