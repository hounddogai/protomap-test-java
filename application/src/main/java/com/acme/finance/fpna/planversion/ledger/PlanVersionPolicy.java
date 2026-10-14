package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.text.Text;

/** A plan version policy. Its code is unique within a tenant. */
public final class PlanVersionPolicy {
    private String code;
    private String name;
    private double floorValue;
    private double fxRate;
    private String title;
    private PlanVersionPolicyStatus status;

    public PlanVersionPolicy(
            String code,
            String name,
            double floorValue,
            double fxRate,
            String title,
            PlanVersionPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.fxRate = fxRate;
        this.title = title;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public PlanVersionPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionPolicyStatus status) {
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

    public boolean canMoveTo(PlanVersionPolicyStatus next) {
        switch (status) {
            case NEW -> {
                return next == PlanVersionPolicyStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PlanVersionPolicyStatus.DONE;
            }
            case DONE -> {
                return next == PlanVersionPolicyStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "plan version policy", code);
    }

    public double weightedVolume() {
        return Math.round((fxRate - floorValue) * 100.0) / 100.0;
    }

    public PlanVersionPolicy copy() {
        return new PlanVersionPolicy(code, name, floorValue, fxRate, title, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
