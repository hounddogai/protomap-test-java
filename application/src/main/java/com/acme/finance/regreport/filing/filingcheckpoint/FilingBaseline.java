package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.text.Text;

/** One filing baseline, with what the planners need to act on it. */
public final class FilingBaseline {
    private String code;
    private final String label;
    private String unit;
    private int startsAt;
    private final double rate;
    private double exposure;
    private int quantity;
    private final String fiscalPeriod;
    private FilingBaselineStatus status;

    public FilingBaseline(
            String code,
            String label,
            String unit,
            int startsAt,
            double rate,
            double exposure,
            int quantity,
            String fiscalPeriod,
            FilingBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.startsAt = startsAt;
        this.rate = rate;
        this.exposure = exposure;
        this.quantity = quantity;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getRate() {
        return rate;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public FilingBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(FilingBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingBaselineStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FilingBaselineStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedExposure() {
        return Math.round((double) startsAt * (double) quantity * 100.0) / 100.0;
    }

    public FilingBaseline copy() {
        return new FilingBaseline(code, label, unit, startsAt, rate, exposure, quantity, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
