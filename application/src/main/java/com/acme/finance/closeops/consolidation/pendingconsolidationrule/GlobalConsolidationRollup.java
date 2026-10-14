package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.text.Text;

/** The record of a global consolidation rollup and its current status. */
public final class GlobalConsolidationRollup {
    private String code;
    private String title;
    private final int attempts;
    private String notes;
    private final String summary;
    private final double approvalLimit;
    private final String unit;
    private final int limit;
    private GlobalConsolidationRollupStatus status;

    public GlobalConsolidationRollup(
            String code,
            String title,
            int attempts,
            String notes,
            String summary,
            double approvalLimit,
            String unit,
            int limit,
            GlobalConsolidationRollupStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.notes = notes;
        this.summary = summary;
        this.approvalLimit = approvalLimit;
        this.unit = unit;
        this.limit = limit;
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

    public int getAttempts() {
        return attempts;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getSummary() {
        return summary;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getUnit() {
        return unit;
    }

    public int getLimit() {
        return limit;
    }

    public GlobalConsolidationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalConsolidationRollupStatus status) {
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

    public boolean canMoveTo(GlobalConsolidationRollupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == GlobalConsolidationRollupStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == GlobalConsolidationRollupStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == GlobalConsolidationRollupStatus.REOPENED;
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

    public void moveTo(GlobalConsolidationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global consolidation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global consolidation rollup", code);
    }

    public double adjustedValue() {
        return Math.round((approvalLimit + (double) attempts) * 100.0) / 100.0;
    }

    public GlobalConsolidationRollup copy() {
        return new GlobalConsolidationRollup(code, title, attempts, notes, summary, approvalLimit, unit, limit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
