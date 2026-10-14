package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.text.Text;

/** The record of a global filing adjustment and its current status. */
public final class GlobalFilingAdjustment {
    private String code;
    private String title;
    private final double cost;
    private int version;
    private double exposure;
    private GlobalFilingAdjustmentStatus status;

    public GlobalFilingAdjustment(
            String code,
            String title,
            double cost,
            int version,
            double exposure,
            GlobalFilingAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.version = version;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public GlobalFilingAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalFilingAdjustmentStatus status) {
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

    public boolean canMoveTo(GlobalFilingAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == GlobalFilingAdjustmentStatus.DRAINING || next == GlobalFilingAdjustmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == GlobalFilingAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalFilingAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global filing adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedExposure() {
        return Math.round((cost - exposure) * 100.0) / 100.0;
    }

    public GlobalFilingAdjustment copy() {
        return new GlobalFilingAdjustment(code, title, cost, version, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
