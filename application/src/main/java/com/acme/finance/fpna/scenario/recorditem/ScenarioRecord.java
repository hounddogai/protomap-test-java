package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a scenario record and its current status. */
public final class ScenarioRecord {
    private String code;
    private final String name;
    private final double score;
    private final String costCenter;
    private final int attempts;
    private final String summary;
    private final String reviewer;
    private final double cost;
    private final boolean approved;
    private final int durationMinutes;
    private final double taxRate;
    private ScenarioRecordStatus status;

    public ScenarioRecord(
            String code,
            String name,
            double score,
            String costCenter,
            int attempts,
            String summary,
            String reviewer,
            double cost,
            boolean approved,
            int durationMinutes,
            double taxRate,
            ScenarioRecordStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.costCenter = costCenter;
        this.attempts = attempts;
        this.summary = summary;
        this.reviewer = reviewer;
        this.cost = cost;
        this.approved = approved;
        this.durationMinutes = durationMinutes;
        this.taxRate = taxRate;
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

    public double getScore() {
        return score;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getSummary() {
        return summary;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public ScenarioRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioRecordStatus status) {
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

    public boolean canMoveTo(ScenarioRecordStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ScenarioRecordStatus.RUNNING;
            }
            case RUNNING -> {
                return next == ScenarioRecordStatus.FAILED;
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

    public void moveTo(ScenarioRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round((cost + (double) attempts) * 100.0) / 100.0;
    }

    public ScenarioRecord copy() {
        return new ScenarioRecord(
                code,
                name,
                score,
                costCenter,
                attempts,
                summary,
                reviewer,
                cost,
                approved,
                durationMinutes,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
