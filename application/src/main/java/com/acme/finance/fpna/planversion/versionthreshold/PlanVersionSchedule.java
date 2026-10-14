package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.text.Text;

/** The record of a plan version schedule and its current status. */
public final class PlanVersionSchedule {
    private final String code;
    private final String label;
    private int updatedAt;
    private double principal;
    private final String counterparty;
    private double minimum;
    private PlanVersionScheduleStatus status;

    public PlanVersionSchedule(
            String code,
            String label,
            int updatedAt,
            double principal,
            String counterparty,
            double minimum,
            PlanVersionScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.principal = principal;
        this.counterparty = counterparty;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public PlanVersionScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionScheduleStatus status) {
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

    public boolean canMoveTo(PlanVersionScheduleStatus next) {
        switch (status) {
            case NEW -> {
                return next == PlanVersionScheduleStatus.RUNNING;
            }
            case QUEUED -> {
                return next == PlanVersionScheduleStatus.FAILED;
            }
            case RUNNING -> {
                return next == PlanVersionScheduleStatus.DONE || next == PlanVersionScheduleStatus.FAILED;
            }
            case DONE -> {
                return next == PlanVersionScheduleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round((double) updatedAt * minimum * 100.0) / 100.0;
    }

    public PlanVersionSchedule copy() {
        return new PlanVersionSchedule(code, label, updatedAt, principal, counterparty, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
