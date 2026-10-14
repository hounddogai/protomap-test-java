package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.text.Text;

/** A period close rule as the period close team keeps it. */
public final class PeriodCloseRule {
    private String code;
    private String name;
    private int batchSize;
    private int windowDays;
    private int revision;
    private PeriodCloseRuleStatus status;

    public PeriodCloseRule(
            String code,
            String name,
            int batchSize,
            int windowDays,
            int revision,
            PeriodCloseRuleStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.windowDays = windowDays;
        this.revision = revision;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public PeriodCloseRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PeriodCloseRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PeriodCloseRuleStatus.PUBLISHED || next == PeriodCloseRuleStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == PeriodCloseRuleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netExposure() {
        return Math.round((double) windowDays * (double) batchSize * 100.0) / 100.0;
    }

    public PeriodCloseRule copy() {
        return new PeriodCloseRule(code, name, batchSize, windowDays, revision, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
