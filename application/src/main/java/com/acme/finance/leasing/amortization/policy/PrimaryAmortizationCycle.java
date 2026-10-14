package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.text.Text;

/** A primary amortization cycle as the amortization team keeps it. */
public final class PrimaryAmortizationCycle {
    private String code;
    private String title;
    private int version;
    private final String costCenter;
    private final int windowDays;
    private final double floorValue;
    private final boolean approved;
    private double fxRate;
    private PrimaryAmortizationCycleStatus status;

    public PrimaryAmortizationCycle(
            String code,
            String title,
            int version,
            String costCenter,
            int windowDays,
            double floorValue,
            boolean approved,
            double fxRate,
            PrimaryAmortizationCycleStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.costCenter = costCenter;
        this.windowDays = windowDays;
        this.floorValue = floorValue;
        this.approved = approved;
        this.fxRate = fxRate;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public PrimaryAmortizationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAmortizationCycleStatus status) {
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

    public boolean canMoveTo(PrimaryAmortizationCycleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PrimaryAmortizationCycleStatus.VALIDATED || next == PrimaryAmortizationCycleStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == PrimaryAmortizationCycleStatus.RETIRED;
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

    public void moveTo(PrimaryAmortizationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary amortization cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "primary amortization cycle", code);
    }

    public double netLoad() {
        return Math.round((floorValue + (double) windowDays) * 100.0) / 100.0;
    }

    public PrimaryAmortizationCycle copy() {
        return new PrimaryAmortizationCycle(
                code,
                title,
                version,
                costCenter,
                windowDays,
                floorValue,
                approved,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
