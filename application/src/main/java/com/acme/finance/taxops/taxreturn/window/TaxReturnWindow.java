package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.kit.text.Text;

/** A tax return window as the tax return team keeps it. */
public final class TaxReturnWindow {
    private final String code;
    private final String name;
    private final String region;
    private final int tenorDays;
    private final String costCenter;
    private final int batchSize;
    private final int valueDate;
    private TaxReturnWindowStatus status;

    public TaxReturnWindow(
            String code,
            String name,
            String region,
            int tenorDays,
            String costCenter,
            int batchSize,
            int valueDate,
            TaxReturnWindowStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.tenorDays = tenorDays;
        this.costCenter = costCenter;
        this.batchSize = batchSize;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getValueDate() {
        return valueDate;
    }

    public TaxReturnWindowStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnWindowStatus status) {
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

    public boolean canMoveTo(TaxReturnWindowStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TaxReturnWindowStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == TaxReturnWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedVolume() {
        return Math.round((double) valueDate * (double) tenorDays * 100.0) / 100.0;
    }

    public TaxReturnWindow copy() {
        return new TaxReturnWindow(code, name, region, tenorDays, costCenter, batchSize, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
