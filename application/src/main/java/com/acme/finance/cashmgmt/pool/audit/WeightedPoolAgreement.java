package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.text.Text;

/** A weighted pool agreement. Its code is unique within a tenant. */
public final class WeightedPoolAgreement {
    private final String code;
    private String label;
    private int windowDays;
    private final boolean active;
    private final double threshold;
    private final double principal;
    private WeightedPoolAgreementStatus status;

    public WeightedPoolAgreement(
            String code,
            String label,
            int windowDays,
            boolean active,
            double threshold,
            double principal,
            WeightedPoolAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.active = active;
        this.threshold = threshold;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public boolean isActive() {
        return active;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getPrincipal() {
        return principal;
    }

    public WeightedPoolAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPoolAgreementStatus status) {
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

    public boolean canMoveTo(WeightedPoolAgreementStatus next) {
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
                return next == WeightedPoolAgreementStatus.RUNNING || next == WeightedPoolAgreementStatus.FAILED;
            }
            case RUNNING -> {
                return next == WeightedPoolAgreementStatus.DONE || next == WeightedPoolAgreementStatus.FAILED;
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

    public void moveTo(WeightedPoolAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted pool agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round((principal + (double) windowDays) * 100.0) / 100.0;
    }

    public WeightedPoolAgreement copy() {
        return new WeightedPoolAgreement(code, label, windowDays, active, threshold, principal, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
