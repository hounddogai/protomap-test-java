package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.text.Text;

/** A right of use baseline as the right of use team keeps it. */
public final class RightOfUseBaseline {
    private String code;
    private String name;
    private final double fxRate;
    private final double budget;
    private String reviewer;
    private final String externalRef;
    private final double discount;
    private int attempts;
    private RightOfUseBaselineStatus status;

    public RightOfUseBaseline(
            String code,
            String name,
            double fxRate,
            double budget,
            String reviewer,
            String externalRef,
            double discount,
            int attempts,
            RightOfUseBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.budget = budget;
        this.reviewer = reviewer;
        this.externalRef = externalRef;
        this.discount = discount;
        this.attempts = attempts;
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

    public double getFxRate() {
        return fxRate;
    }

    public double getBudget() {
        return budget;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public RightOfUseBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseBaselineStatus status) {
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

    public boolean canMoveTo(RightOfUseBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RightOfUseBaselineStatus.VALIDATED || next == RightOfUseBaselineStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RightOfUseBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "right of use baseline", code);
    }

    public double weightedExposure() {
        return Math.round((discount - (double) attempts) * 100.0) / 100.0;
    }

    public RightOfUseBaseline copy() {
        return new RightOfUseBaseline(code, name, fxRate, budget, reviewer, externalRef, discount, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
