package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.text.Text;

/** A primary headcount plan checkpoint. Its code is unique within a tenant. */
public final class PrimaryHeadcountPlanCheckpoint {
    private final String code;
    private final String title;
    private final String description;
    private final double budget;
    private final double score;
    private final boolean approved;
    private final String ledgerCode;
    private final int sequence;
    private final boolean visible;
    private final String checksum;
    private final boolean archived;
    private PrimaryHeadcountPlanCheckpointStatus status;

    public PrimaryHeadcountPlanCheckpoint(
            String code,
            String title,
            String description,
            double budget,
            double score,
            boolean approved,
            String ledgerCode,
            int sequence,
            boolean visible,
            String checksum,
            boolean archived,
            PrimaryHeadcountPlanCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.score = score;
        this.approved = approved;
        this.ledgerCode = ledgerCode;
        this.sequence = sequence;
        this.visible = visible;
        this.checksum = checksum;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public double getScore() {
        return score;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isArchived() {
        return archived;
    }

    public PrimaryHeadcountPlanCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryHeadcountPlanCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryHeadcountPlanCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PrimaryHeadcountPlanCheckpointStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PrimaryHeadcountPlanCheckpointStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PrimaryHeadcountPlanCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary headcount plan checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary headcount plan checkpoint", code);
    }

    public double projectedVolume() {
        return Math.round((score - (double) sequence) * 100.0) / 100.0;
    }

    public PrimaryHeadcountPlanCheckpoint copy() {
        return new PrimaryHeadcountPlanCheckpoint(
                code,
                title,
                description,
                budget,
                score,
                approved,
                ledgerCode,
                sequence,
                visible,
                checksum,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
