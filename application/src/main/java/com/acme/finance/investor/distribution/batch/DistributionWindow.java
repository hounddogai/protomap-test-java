package com.acme.finance.investor.distribution.batch;

import com.acme.finance.kit.text.Text;

/** One distribution window, with what the planners need to act on it. */
public final class DistributionWindow {
    private String code;
    private final String title;
    private String counterparty;
    private double floorValue;
    private final double exposure;
    private final int graceDays;
    private final double rate;
    private String costCenter;
    private DistributionWindowStatus status;

    public DistributionWindow(
            String code,
            String title,
            String counterparty,
            double floorValue,
            double exposure,
            int graceDays,
            double rate,
            String costCenter,
            DistributionWindowStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.floorValue = floorValue;
        this.exposure = exposure;
        this.graceDays = graceDays;
        this.rate = rate;
        this.costCenter = costCenter;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getExposure() {
        return exposure;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getRate() {
        return rate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public DistributionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DistributionWindowStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == DistributionWindowStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DistributionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round((floorValue - rate) * 100.0) / 100.0;
    }

    public DistributionWindow copy() {
        return new DistributionWindow(
                code,
                title,
                counterparty,
                floorValue,
                exposure,
                graceDays,
                rate,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
