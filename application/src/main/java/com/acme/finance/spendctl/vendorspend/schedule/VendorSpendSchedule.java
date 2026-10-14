package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.text.Text;

/** A vendor spend schedule. Its code is unique within a tenant. */
public final class VendorSpendSchedule {
    private String code;
    private final String name;
    private final double rate;
    private final double cost;
    private double ceiling;
    private final double ratio;
    private int endsAt;
    private final String title;
    private final boolean visible;
    private String description;
    private VendorSpendScheduleStatus status;

    public VendorSpendSchedule(
            String code,
            String name,
            double rate,
            double cost,
            double ceiling,
            double ratio,
            int endsAt,
            String title,
            boolean visible,
            String description,
            VendorSpendScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.cost = cost;
        this.ceiling = ceiling;
        this.ratio = ratio;
        this.endsAt = endsAt;
        this.title = title;
        this.visible = visible;
        this.description = description;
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

    public double getRate() {
        return rate;
    }

    public double getCost() {
        return cost;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getRatio() {
        return ratio;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public VendorSpendScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendScheduleStatus status) {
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

    public boolean canMoveTo(VendorSpendScheduleStatus next) {
        switch (status) {
            case NEW -> {
                return next == VendorSpendScheduleStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == VendorSpendScheduleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round((ratio + rate) * 100.0) / 100.0;
    }

    public VendorSpendSchedule copy() {
        return new VendorSpendSchedule(
                code,
                name,
                rate,
                cost,
                ceiling,
                ratio,
                endsAt,
                title,
                visible,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
