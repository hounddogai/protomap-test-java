package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.kit.text.Text;

/** A tax return baseline as the tax return team keeps it. */
public final class TaxReturnBaseline {
    private String code;
    private String title;
    private double cost;
    private String reviewer;
    private final double exposure;
    private TaxReturnBaselineStatus status;

    public TaxReturnBaseline(
            String code,
            String title,
            double cost,
            String reviewer,
            double exposure,
            TaxReturnBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.reviewer = reviewer;
        this.exposure = exposure;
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

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getExposure() {
        return exposure;
    }

    public TaxReturnBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                return next == TaxReturnBaselineStatus.WARMING || next == TaxReturnBaselineStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == TaxReturnBaselineStatus.DRAINING;
            }
            case DRAINING -> {
                return next == TaxReturnBaselineStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedTotal() {
        return Math.round(cost * exposure * 100.0) / 100.0;
    }

    public TaxReturnBaseline copy() {
        return new TaxReturnBaseline(code, title, cost, reviewer, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
