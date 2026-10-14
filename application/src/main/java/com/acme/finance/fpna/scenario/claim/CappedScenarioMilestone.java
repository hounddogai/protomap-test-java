package com.acme.finance.fpna.scenario.claim;

import com.acme.finance.kit.text.Text;

/** A capped scenario milestone. Its code is unique within a tenant. */
public final class CappedScenarioMilestone {
    private String code;
    private final String title;
    private final double score;
    private int batchSize;
    private String externalRef;
    private CappedScenarioMilestoneStatus status;

    public CappedScenarioMilestone(
            String code,
            String title,
            double score,
            int batchSize,
            String externalRef,
            CappedScenarioMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.batchSize = batchSize;
        this.externalRef = externalRef;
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

    public double getScore() {
        return score;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public CappedScenarioMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(CappedScenarioMilestoneStatus status) {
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

    public boolean canMoveTo(CappedScenarioMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CappedScenarioMilestoneStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CappedScenarioMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped scenario milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netTotal() {
        return Math.round((double) batchSize * score * 100.0) / 100.0;
    }

    public CappedScenarioMilestone copy() {
        return new CappedScenarioMilestone(code, title, score, batchSize, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
