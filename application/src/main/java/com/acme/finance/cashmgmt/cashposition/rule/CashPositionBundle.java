package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.text.Text;

/** One cash position bundle, with what the planners need to act on it. */
public final class CashPositionBundle {
    private String code;
    private final String name;
    private double cost;
    private double ratio;
    private final double exposure;
    private int endsAt;
    private CashPositionBundleStatus status;

    public CashPositionBundle(
            String code,
            String name,
            double cost,
            double ratio,
            double exposure,
            int endsAt,
            CashPositionBundleStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.ratio = ratio;
        this.exposure = exposure;
        this.endsAt = endsAt;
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

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getExposure() {
        return exposure;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public CashPositionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionBundleStatus status) {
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

    public boolean canMoveTo(CashPositionBundleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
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
                return next == CashPositionBundleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedValue() {
        return Math.round((ratio + (double) endsAt) * 100.0) / 100.0;
    }

    public CashPositionBundle copy() {
        return new CashPositionBundle(code, name, cost, ratio, exposure, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
