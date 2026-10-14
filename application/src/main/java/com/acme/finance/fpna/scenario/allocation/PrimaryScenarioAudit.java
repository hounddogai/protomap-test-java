package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.text.Text;

/** One primary scenario audit, with what the planners need to act on it. */
public final class PrimaryScenarioAudit {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private int createdAt;
    private final String reviewer;
    private final double rate;
    private int version;
    private final String description;
    private final double score;
    private PrimaryScenarioAuditStatus status;

    public PrimaryScenarioAudit(
            String code,
            String name,
            int durationMinutes,
            int createdAt,
            String reviewer,
            double rate,
            int version,
            String description,
            double score,
            PrimaryScenarioAuditStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.reviewer = reviewer;
        this.rate = rate;
        this.version = version;
        this.description = description;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getRate() {
        return rate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getDescription() {
        return description;
    }

    public double getScore() {
        return score;
    }

    public PrimaryScenarioAuditStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryScenarioAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryScenarioAuditStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == PrimaryScenarioAuditStatus.FAILED;
            }
            case RUNNING -> {
                return next == PrimaryScenarioAuditStatus.DONE || next == PrimaryScenarioAuditStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryScenarioAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary scenario audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round(((double) createdAt + score) * 100.0) / 100.0;
    }

    public PrimaryScenarioAudit copy() {
        return new PrimaryScenarioAudit(
                code,
                name,
                durationMinutes,
                createdAt,
                reviewer,
                rate,
                version,
                description,
                score,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
