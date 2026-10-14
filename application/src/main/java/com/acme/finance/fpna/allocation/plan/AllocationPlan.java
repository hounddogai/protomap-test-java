package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.text.Text;

/** One allocation plan, with what the planners need to act on it. */
public final class AllocationPlan {
    private String code;
    private String label;
    private final double fxRate;
    private String title;
    private final int durationMinutes;
    private final double rate;
    private final int retries;
    private AllocationPlanStatus status;

    public AllocationPlan(
            String code,
            String label,
            double fxRate,
            String title,
            int durationMinutes,
            double rate,
            int retries,
            AllocationPlanStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.rate = rate;
        this.retries = retries;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getRate() {
        return rate;
    }

    public int getRetries() {
        return retries;
    }

    public AllocationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationPlanStatus status) {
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

    public boolean canMoveTo(AllocationPlanStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AllocationPlanStatus.DONE || next == AllocationPlanStatus.FAILED;
            }
            case RUNNING -> {
                return next == AllocationPlanStatus.FAILED;
            }
            case DONE -> {
                return next == AllocationPlanStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(AllocationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) durationMinutes - (double) retries) * 100.0) / 100.0;
    }

    public AllocationPlan copy() {
        return new AllocationPlan(code, label, fxRate, title, durationMinutes, rate, retries, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
