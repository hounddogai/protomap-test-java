package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.text.Text;

/** A elimination segment. Its code is unique within a tenant. */
public final class EliminationSegment {
    private final String code;
    private final String title;
    private int startsAt;
    private final String description;
    private final String externalRef;
    private final double cost;
    private int version;
    private final String reviewer;
    private EliminationSegmentStatus status;

    public EliminationSegment(
            String code,
            String title,
            int startsAt,
            String description,
            String externalRef,
            double cost,
            int version,
            String reviewer,
            EliminationSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.description = description;
        this.externalRef = externalRef;
        this.cost = cost;
        this.version = version;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getDescription() {
        return description;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getCost() {
        return cost;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getReviewer() {
        return reviewer;
    }

    public EliminationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationSegmentStatus status) {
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

    public boolean canMoveTo(EliminationSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == EliminationSegmentStatus.REJECTED || next == EliminationSegmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == EliminationSegmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(EliminationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "elimination segment", code);
    }

    public double effectiveLoad() {
        return Math.round((cost + (double) version) * 100.0) / 100.0;
    }

    public EliminationSegment copy() {
        return new EliminationSegment(code, title, startsAt, description, externalRef, cost, version, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
