package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.text.Text;

/** One scenario target, with what the planners need to act on it. */
public final class ScenarioTarget {
    private final String code;
    private final String label;
    private final String ledgerCode;
    private final String source;
    private int createdAt;
    private final String summary;
    private final double ratio;
    private final boolean archived;
    private final int capacity;
    private final int startsAt;
    private ScenarioTargetStatus status;

    public ScenarioTarget(
            String code,
            String label,
            String ledgerCode,
            String source,
            int createdAt,
            String summary,
            double ratio,
            boolean archived,
            int capacity,
            int startsAt,
            ScenarioTargetStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.source = source;
        this.createdAt = createdAt;
        this.summary = summary;
        this.ratio = ratio;
        this.archived = archived;
        this.capacity = capacity;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSource() {
        return source;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSummary() {
        return summary;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public ScenarioTargetStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScenarioTargetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ScenarioTargetStatus.RESOLVED || next == ScenarioTargetStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == ScenarioTargetStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == ScenarioTargetStatus.REOPENED || next == ScenarioTargetStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "scenario target", code);
    }

    public double netVolume() {
        return Math.round(((double) startsAt + (double) createdAt) * 100.0) / 100.0;
    }

    public ScenarioTarget copy() {
        return new ScenarioTarget(
                code,
                label,
                ledgerCode,
                source,
                createdAt,
                summary,
                ratio,
                archived,
                capacity,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
