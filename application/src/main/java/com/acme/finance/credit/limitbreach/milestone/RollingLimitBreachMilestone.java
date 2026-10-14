package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.text.Text;

/** One rolling limit breach milestone, with what the planners need to act on it. */
public final class RollingLimitBreachMilestone {
    private final String code;
    private String title;
    private final String glAccount;
    private String summary;
    private final double exposure;
    private int batchSize;
    private final String externalRef;
    private RollingLimitBreachMilestoneStatus status;

    public RollingLimitBreachMilestone(
            String code,
            String title,
            String glAccount,
            String summary,
            double exposure,
            int batchSize,
            String externalRef,
            RollingLimitBreachMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.summary = summary;
        this.exposure = exposure;
        this.batchSize = batchSize;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getExposure() {
        return exposure;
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

    public RollingLimitBreachMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RollingLimitBreachMilestoneStatus status) {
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

    public boolean canMoveTo(RollingLimitBreachMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == RollingLimitBreachMilestoneStatus.FAILED;
            }
            case RUNNING -> {
                return next == RollingLimitBreachMilestoneStatus.DONE || next == RollingLimitBreachMilestoneStatus.FAILED;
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

    public void moveTo(RollingLimitBreachMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling limit breach milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round((exposure + (double) batchSize) * 100.0) / 100.0;
    }

    public RollingLimitBreachMilestone copy() {
        return new RollingLimitBreachMilestone(
                code,
                title,
                glAccount,
                summary,
                exposure,
                batchSize,
                externalRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
